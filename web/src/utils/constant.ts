// src/utils/constant.ts

export const HttpCode = {
  // 成功状态码
  SUCCESS: 200,
  OK: 200,

  // 错误状态码
  TOKEN_EXPIRED: 401,
  TOKEN_INVALID: 403,
  TOKEN_MISSING: 401,
  TOKEN_PARSE_ERROR: 401,
  
  // 其他常用错误
  NOT_FOUND: 404,
  SERVER_ERROR: 500
}