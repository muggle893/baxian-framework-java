package org.txf.baxianfileservice.service;

import org.springframework.web.multipart.MultipartFile;
import org.txf.baxianfileservice.domain.dto.FileDTO;
import org.txf.baxianfileservice.domain.dto.SignDTO;

public interface FileService {
    public FileDTO upload(MultipartFile file);
    public SignDTO sign();
}
