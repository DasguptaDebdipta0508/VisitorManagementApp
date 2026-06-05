package com.dd.utility;

import java.io.ByteArrayOutputStream;
import java.util.Base64;

import org.springframework.stereotype.Component;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

@Component
public class QRCodeGeneratorUtil {

   // 1. generates QR and sends in string format 
    public String generateQRCodeBase64(String content) {
        if (content == null || content.trim().isEmpty()) {
            throw new IllegalArgumentException("QR Code content text parameter cannot be empty");
        }

        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            
            // Encode the string into a 250x250 pixel binary structural matrix
            BitMatrix bitMatrix = qrCodeWriter.encode(content.trim(), BarcodeFormat.QR_CODE, 250, 250);
            
            // Open a stream buffer to catch the raw image bytes
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            
            // Write the matrix structure onto the stream layer as a PNG image file
            MatrixToImageWriter.writeToStream(bitMatrix, "PNG", outputStream);
            byte[] qrCodeBytes = outputStream.toByteArray();
            
            // Convert the binary image into an inline base64 string prefix representation
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(qrCodeBytes);
            
        } catch (Exception e) {
            // Wrap underlying structural compilation or rendering errors cleanly
            throw new RuntimeException("Failed to generate tracking QR code matrix stream asset: " + e.getMessage(), e);
        }
    }
}