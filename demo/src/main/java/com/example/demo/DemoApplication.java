package com.example.demo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;

import org.docx4j.Docx4J;
import org.docx4j.openpackaging.packages.WordprocessingMLPackage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);

		converterDocxToPdf();

	}

	private static void converterDocxToPdf() {

		String path = "C:\\sigs\\RCTRC_SOMPO_896_14012026_887_10022026.DOCX";

		try {
			File docxFile = new File(path);

			if (!docxFile.exists()) {
				throw new RuntimeException("Arquivo DOCX não encontrado: " + path);
			}

			// Gera o nome do PDF automaticamente
			String pdfPath = path.replaceAll("(?i)\\.docx$", ".pdf");
			File pdfFile = new File(pdfPath);

			WordprocessingMLPackage wordMLPackage = WordprocessingMLPackage.load(docxFile);

			try (OutputStream out = new FileOutputStream(pdfFile)) {
				Docx4J.toPDF(wordMLPackage, out);
			}

			System.out.println("PDF gerado com sucesso em: " + pdfPath);

		} catch (Exception e) {
			throw new RuntimeException("Erro ao converter DOCX para PDF", e);
		}

		System.out.println(path);
	}
}
