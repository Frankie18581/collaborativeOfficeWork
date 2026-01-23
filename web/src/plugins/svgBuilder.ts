import type { Plugin } from 'vite'
import fs from 'fs'
import path from 'path'

let idPerfix = ""
const svgTitle = /<svg([^>+].*?)>/
const clearHeightWidth = /(width|height)="([^>+].*?)"/g
const hasViewBox = /(viewBox="[^>+].*?")/g
const clearReturn = /(\r)|(\n)/g

function findSvgFile(dir: string): string[] {
  const svgRes: string[] = []
  try {
    const dirents = fs.readdirSync(dir, {
      withFileTypes: true
    })
    
    for (const dirent of dirents) {
      const fullPath = path.join(dir, dirent.name)
      if (dirent.isDirectory()) {
        svgRes.push(...findSvgFile(fullPath))
      } else if (dirent.name.endsWith('.svg')) {
        try {
          const svg = fs.readFileSync(fullPath, 'utf-8')
            .replace(clearReturn, "")
            .replace(svgTitle, ($1, $2) => {
              let width = '24'
              let height = '24'
              let content = $2.replace(clearHeightWidth, (s1, s2, s3) => {
                if (s2 === "width") {
                  width = s3
                } else if (s2 === "height") {
                  height = s3
                }
                return ""
              })
              if (!hasViewBox.test($2)) {
                content += `viewBox="0 0 ${width} ${height}"`
              }
              return `<symbol id="${idPerfix}-${dirent.name.replace(".svg", "")}" ${content}>`
            })
            .replace("</svg>", "</symbol>")
          svgRes.push(svg)
        } catch (error) {
          console.error(`Failed to read SVG file: ${fullPath}`, error)
        }
      }
    }
  } catch (error) {
    console.error(`Failed to read SVG directory: ${dir}`, error)
  }
  return svgRes
}

export const svgBuilder = (path: string, perfix = "icon"): Plugin => {
  if (path === "") return {
    name: "svg-transform",
    transformIndexHtml(html: string) {
      return html
    }
  }

  idPerfix = perfix
  const res = findSvgFile(path)

  return {
    name: "svg-transform",
    transformIndexHtml(html: string) {
      return html.replace(
        "<body>",
        `
          <body>
            <svg xmlns="http://www.w3.org/2000/svg" xmlns:xlink="http://www.w3.org/1999/xlink" style="position: absolute; width: 0; height: 0">
              ${res.join("")}
            </svg>
        `
      )
    }
  }
} 