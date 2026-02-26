package com.kwkj.collaborativeoffice.base;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.util.StringUtils;

/**
 * 控制器基类
 */
public abstract class BaseController {
	protected Logger logger = LoggerFactory.getLogger(this.getClass());

	@Resource
	protected HttpServletRequest request;
	@Resource
	protected HttpServletResponse response;
	/*@Resource
	protected JwtTokenUtil jwtTokenUtil;*/

	protected <T> Page<T> buildPage(com.kwkj.collaborativeoffice.base.ReqBodyObj<?> param) {
		Page<T> page = new Page<T>(param.getCurrent(),param.getSize());
		return page;
	}

	/*protected Long getUserId(){
		String bearerToken = request != null ? request.getHeader(HttpHeaders.AUTHORIZATION) : null;
		String token = jwtTokenUtil.extractTokenFromHeader(bearerToken);
		if (StringUtils.hasText(token)){
			Object userIdObj = jwtTokenUtil.getCustomClaim(token,"userId");
			if (userIdObj != null){
				// 处理Integer和Long两种类型
				if (userIdObj instanceof Number) {
					return ((Number) userIdObj).longValue();
				}
				// 如果是字符串，尝试转换为Long
				try {
					return Long.parseLong(userIdObj.toString());
				} catch (NumberFormatException e) {
					logger.warn("无法解析用户ID: {}", userIdObj);
				}
			}
		}
		return null;
	}

	protected String getUserName(){
		String bearerToken = request != null ? request.getHeader(HttpHeaders.AUTHORIZATION) : null;
		String token = jwtTokenUtil.extractTokenFromHeader(bearerToken);
		if (StringUtils.hasText(token)){
			Object userNameObj = jwtTokenUtil.getCustomClaim(token,"userName");
			if (userNameObj != null){
				return userNameObj.toString();
			}
		}
		return null;
	}*/

	protected Long getUserId(){
		return 123L;
	}
}