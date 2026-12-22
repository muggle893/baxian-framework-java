package org.txf.baxianfileservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.txf.baxiancommoncore.utils.BeanCopyUtil;
import org.txf.baxiancommondomain.domain.R;
import org.txf.baxianfileservice.domain.dto.FileDTO;
import org.txf.baxianfileservice.domain.dto.SignDTO;
import org.txf.baxianfileservice.domain.vo.FileVO;
import org.txf.baxianfileservice.domain.vo.SignVO;
import org.txf.baxianfileservice.service.FileService;

@RestController
public class FileController {
    @Autowired
    private FileService fileService;


    @PostMapping("/upload")
    public R<FileVO> upload(MultipartFile file) {
        FileDTO fileDTO = fileService.upload(file);
        FileVO fileVO = new FileVO();
        BeanCopyUtil.copyProperties(fileDTO, fileVO);
        return R.ok(fileVO);
    }

    @GetMapping("/sign")
    public R<SignVO> sign() {
        SignDTO signDTO = fileService.sign();
        SignVO signVO = new SignVO();
        BeanCopyUtil.copyProperties(signDTO, signVO);
        return R.ok(signVO);
    }
}
