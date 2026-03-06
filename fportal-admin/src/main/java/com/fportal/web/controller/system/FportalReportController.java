package com.fportal.web.controller.system;

import java.util.*;
import java.util.stream.Collectors;

import com.fportal.system.service.ISysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alibaba.fastjson2.JSONObject;
import com.fportal.common.core.controller.BaseController;
import com.fportal.common.core.domain.entity.SysUser;
import com.fportal.common.core.domain.model.LoginUser;

@RestController
@RequestMapping("/fportalvueReport")
public class FportalReportController extends BaseController {
	@Autowired
	private ISysMenuService menuService;
	@GetMapping("/getTokenData")
	public JSONObject getTokenData(@RequestParam String token) {
		LoginUser loginUser = super.getLoginUser();
		if (loginUser == null) {
			return makeResultData(false, "当前会话已过期或不存在！", null);
		}
	   List<String> allPerms=this.menuService.selecThirdtMenuPerms();
		SysUser sysUser = loginUser.getUser();
		JSONObject tokenData = this.userConverter(sysUser);
		if(sysUser.isAdmin()){
			ArrayList<String> list=new ArrayList<>(allPerms);
			tokenData.put("reportBtnGroup",list);
		}else {
			//非超管
		 Set<String> userPerms=loginUser.getPermissions();
			ArrayList<String> list = allPerms.stream()
					.filter(userPerms::contains)     // 过滤出 Set 中包含的元素
					.collect(Collectors.toCollection(ArrayList::new));
			tokenData.put("reportBtnGroup",list);
		}
		tokenData.put("sessionId", loginUser.getToken());
		tokenData.put("isAdmin", 2);
		//tokenData.put("isAdmin", sysUser.isAdmin());
		tokenData.put("token", token);
		//1902989809011642370 zyh测试报表权限

//		list.add("excel_search_1904715906875113473");
//	list.add("excel_edit_1904715906875113473");
//		list.add("excel_export_1904715906875113473");
//		list.add("excel_print_1904715906875113473");
//		list.add("word_search_1901877401559982081");
//		list.add("word_export_1901877401559982081");
//		list.add("word_print_1901877401559982081");
//		list.add("page_reportTpl_search");
//		list.add("page_reportTpl_edit");
//		list.add("page_reportTpl_delete");
//		list.add("page_docTpl_delete");
//		list.add("page_docTpl_search");
//		list.add("page_docTpl_edit");
//		list.add("page_docTpl_delete");
//		list.add("page_screenTpl_search");
//		list.add("page_screenTpl_edit");
//		list.add("page_screenTpl_delete");
//		list.add("page_reportDatasource_search");
//		list.add("page_reportDatasource_edit");
//		list.add("page_reportDatasource_delete");

		return this.makeResultData(true, null, tokenData);
	}

	private JSONObject makeResultData(boolean success, String errorMsg, Object data) {
		JSONObject result = new JSONObject();
		result.put("success", success);
		result.put("errorMessage", errorMsg);
		result.put("data", data);
		return result;
	}

	private JSONObject userConverter(SysUser user) {
		JSONObject result = new JSONObject();
		result.put("userId", user.getUserId());
		result.put("loginName", user.getUserName());
		result.put("showName", user.getNickName());
		result.put("deptId", user.getDeptId());
		result.put("deptName", user.getDept().getDeptName());
		if (user.getDept() != null) {
			Map<String, Object> deptIdDictMap = new HashMap<>(2);
			deptIdDictMap.put("id", user.getDept().getDeptId());
			deptIdDictMap.put("name", user.getDept().getDeptName());
			result.put("deptIdDictMap", deptIdDictMap);
		}
		return result;
	}

}
