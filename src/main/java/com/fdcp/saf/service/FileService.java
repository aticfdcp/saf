package com.fdcp.saf.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.fdcp.saf.service.impl.FileServiceImpl.ResultadoDocumento;

public interface FileService {
	String createProfile(MultipartFile file)throws Exception;
	ResultadoDocumento createDocument(MultipartFile file) throws IOException;

}
