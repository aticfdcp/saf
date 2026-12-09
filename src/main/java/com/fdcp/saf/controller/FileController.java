package com.fdcp.saf.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fdcp.saf.service.FileService;
import com.fdcp.saf.service.impl.FileServiceImpl.ResultadoDocumento;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/saf/user/upload")
//@RequestMapping("/user/upload")
@RequiredArgsConstructor
public class FileController {
	private final FileService fileService;
	
	@PostMapping("/createProfile")
	public ResponseEntity<String> createProfile(@RequestParam(value = "file") MultipartFile file){
		try {
			return new ResponseEntity<>(this.fileService.createProfile(file) ,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PostMapping("/createDocument")
	public ResponseEntity<ResultadoDocumento> createDocument(@RequestParam(value = "file") MultipartFile file){
		try {
			return new ResponseEntity<>(this.fileService.createDocument(file) ,HttpStatus.OK);
		}catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
