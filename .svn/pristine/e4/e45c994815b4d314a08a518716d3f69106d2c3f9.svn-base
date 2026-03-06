package com.fportal.web.controller.common;

import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fportal.common.constant.HttpStatus;
import com.fportal.system.domain.SysBillBusiType;
import com.fportal.system.domain.SysUploadFile;
import com.fportal.system.service.ISysBillBusiTypeService;
import com.fportal.system.service.ISysUploadFileService;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.fportal.common.config.FPortalConfig;
import com.fportal.common.constant.Constants;
import com.fportal.common.core.domain.AjaxResult;
import com.fportal.common.utils.StringUtils;
import com.fportal.common.utils.file.FileUploadUtils;
import com.fportal.common.utils.file.FileUtils;
import com.fportal.framework.config.ServerConfig;

/**
 * 通用请求处理
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/common")
public class CommonController
{
    private static final Logger log = LoggerFactory.getLogger(CommonController.class);

    @Autowired
    private ServerConfig serverConfig;

    private static final String FILE_DELIMETER = ",";
    @Autowired
    private ISysBillBusiTypeService sysBillBusiTypeService;
    @Autowired
    private ISysUploadFileService sysUploadFileService;

    /**
     * 通用下载请求
     * 
     * @param fileName 文件名称
     * @param delete 是否删除
     */
    @GetMapping("/download")
    public void fileDownload(String fileName, Boolean delete, HttpServletResponse response, HttpServletRequest request)
    {
        try
        {
            if (!FileUtils.checkAllowDownload(fileName))
            {
                throw new Exception(StringUtils.format("文件名称({})非法，不允许下载。 ", fileName));
            }
            String realFileName = System.currentTimeMillis() + fileName.substring(fileName.indexOf("_") + 1);
            String filePath = FPortalConfig.getDownloadPath() + fileName;

            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, realFileName);
            FileUtils.writeBytes(filePath, response.getOutputStream());
            if (delete)
            {
                FileUtils.deleteFile(filePath);
            }
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }
    @PostMapping("/supportfiletype")
    public AjaxResult getAllSupportFileType() throws Exception
    {
        try
        {
            AjaxResult ajax = AjaxResult.success();
            ajax.put("supportfiletype",  FileUploadUtils.getAllFileType());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 通用上传请求（单个）
     */
    @PostMapping("/upload")
    public AjaxResult uploadFile(MultipartFile file) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = FPortalConfig.getUploadPath();
            // 上传并返回新文件名称
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;
            AjaxResult ajax = AjaxResult.success();
            ajax.put("url", url);
            ajax.put("fileName", fileName);
            ajax.put("newFileName", FileUtils.getName(fileName));
            ajax.put("originalFilename", file.getOriginalFilename());
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }
    /**
     * 通用上传请求（单个）【带业务分类】
     */
    @PostMapping("/uploadcommon")
    public AjaxResult uploadFileCommon(MultipartFile file, SysUploadFile sysUploadFile) throws Exception
    {
//        return new AjaxResult(502, "测试");
        AjaxResult ajax = AjaxResult.success();
        try
        {
            SysBillBusiType sysBillBusiType= sysBillBusiTypeService.selectSysBillBusiTypeById(sysUploadFile.getBusiTypeId());
            if(sysBillBusiType==null){
                throw new Exception("上传处理出错，业务类型为空");
            }

            // 上传文件路径
            String filePath = FPortalConfig.getUploadPath();
            if(filePath.endsWith("/")){
                filePath = filePath+sysBillBusiType.getBusiCode()+"/"+sysBillBusiType.getTypeCode();
            }else {
                filePath = filePath+"/"+sysBillBusiType.getBusiCode()+"/"+sysBillBusiType.getTypeCode();
            }
            // 上传并返回新文件名称 file.getOriginalFilename()
            String fileName = FileUploadUtils.upload(filePath, file);
            String url = serverConfig.getUrl() + fileName;

            if(sysUploadFile.getId()!=null&&sysUploadFile.getId()>0){
                //修改
                //上传文件定义原始文件名称
                if(StringUtils.isEmpty(sysUploadFile.getOriginalFileName())){
                    sysUploadFile.setOriginalFileName(file.getOriginalFilename());
                }
                if(StringUtils.isEmpty(sysUploadFile.getFileName())){
                    sysUploadFile.setFileName(FileUtils.getName(fileName));
                }
                sysUploadFile.setFileUrl(fileName);
                sysUploadFile.setCommonTypeId(sysUploadFile.getCommonTypeId());//通用id
                String extension = FilenameUtils.getExtension(fileName);
                sysUploadFile.setFileDetailType(extension);
                int count= sysUploadFileService.updateSysUploadFile(sysUploadFile);
                ajax.put("insertCount", count);
                ajax.put("url", url);
                ajax.put("fileName", fileName);
                ajax.put("newFileName", FileUtils.getName(fileName));
                ajax.put("originalFilename", file.getOriginalFilename());

            }else {
                //新增
                SysUploadFile add=new SysUploadFile();

                //上传文件定义原始文件名称
                if(StringUtils.isEmpty(sysUploadFile.getOriginalFileName())){
                    add.setOriginalFileName(file.getOriginalFilename());
                }else {
                    add.setOriginalFileName(sysUploadFile.getOriginalFileName());
                }

                add.setBusiClassId(sysUploadFile.getBusiClassId());
                add.setBusiTypeId(sysUploadFile.getBusiTypeId());
                add.setBusiNo(sysUploadFile.getBusiNo());
                add.setBusiId(sysUploadFile.getBusiId());
                add.setCommonTypeId(sysUploadFile.getCommonTypeId());
                add.setFileState(1l);
                //上传文件名称
                if(StringUtils.isEmpty(sysUploadFile.getFileName())){
                    add.setFileName(FileUtils.getName(fileName));
                }else {
                    add.setFileName(sysUploadFile.getFileName());
                }

                add.setFileUrl(fileName);
                add.setCommonTypeId(sysUploadFile.getCommonTypeId());//通用id
                String extension = FilenameUtils.getExtension(fileName);
                add.setFileDetailType(extension);
                int count= sysUploadFileService.insertSysUploadFile(add);
                ajax.put("insertCount", count);
                ajax.put("url", url);
                ajax.put("fileName", fileName);
                ajax.put("newFileName", FileUtils.getName(fileName));
                ajax.put("originalFilename", file.getOriginalFilename());
            }

        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
        return ajax;

    }
    /**
     * 通用上传请求（多个）
     */
    @PostMapping("/uploads")
    public AjaxResult uploadFiles(List<MultipartFile> files) throws Exception
    {
        try
        {
            // 上传文件路径
            String filePath = FPortalConfig.getUploadPath();
            List<String> urls = new ArrayList<String>();
            List<String> fileNames = new ArrayList<String>();
            List<String> newFileNames = new ArrayList<String>();
            List<String> originalFilenames = new ArrayList<String>();
            for (MultipartFile file : files)
            {
                // 上传并返回新文件名称
                String fileName = FileUploadUtils.upload(filePath, file);
                String url = serverConfig.getUrl() + fileName;
                urls.add(url);
                fileNames.add(fileName);
                newFileNames.add(FileUtils.getName(fileName));
                originalFilenames.add(file.getOriginalFilename());
            }
            AjaxResult ajax = AjaxResult.success();
            ajax.put("urls", StringUtils.join(urls, FILE_DELIMETER));
            ajax.put("fileNames", StringUtils.join(fileNames, FILE_DELIMETER));
            ajax.put("newFileNames", StringUtils.join(newFileNames, FILE_DELIMETER));
            ajax.put("originalFilenames", StringUtils.join(originalFilenames, FILE_DELIMETER));
            return ajax;
        }
        catch (Exception e)
        {
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 本地资源通用下载
     */
    @GetMapping("/download/resource")
    public void resourceDownload(String resource, HttpServletRequest request, HttpServletResponse response)
            throws Exception
    {
        try
        {
            if (!FileUtils.checkAllowDownload(resource))
            {
                throw new Exception(StringUtils.format("资源文件({})非法，不允许下载。 ", resource));
            }
            // 本地资源路径
            String localPath = FPortalConfig.getProfile();
            // 数据库资源地址
            String downloadPath = localPath + StringUtils.substringAfter(resource, Constants.RESOURCE_PREFIX);
            // 下载名称
            String downloadName = StringUtils.substringAfterLast(downloadPath, "/");
            response.setContentType(MediaType.APPLICATION_OCTET_STREAM_VALUE);
            FileUtils.setAttachmentResponseHeader(response, downloadName);
            FileUtils.writeBytes(downloadPath, response.getOutputStream());
        }
        catch (Exception e)
        {
            log.error("下载文件失败", e);
        }
    }
}
