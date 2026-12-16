package com.zinah.utils;

import com.zinah.model.Reservation;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType0Font;
import org.apache.pdfbox.pdmodel.font.PDFont;

import java.io.File;
import java.io.IOException;

public class GenerateurPDF {

    public static byte[] genererTicket(Reservation reservation) throws IOException {
        
        PDDocument document = new PDDocument();
        
       
        PDPage page = new PDPage(PDRectangle.A4);
        document.addPage(page);
        
       
        PDFont font = PDType0Font.load(document, new File("/usr/share/fonts/truetype/dejavu/DejaVuSans.ttf"));
        PDFont fontBold = PDType0Font.load(document, new File("/usr/share/fonts/truetype/dejavu/DejaVuSans-Bold.ttf"));
        
        
        PDPageContentStream contentStream = new PDPageContentStream(document, page);
        
    
        contentStream.beginText();
        contentStream.setFont(fontBold, 24);
        contentStream.newLineAtOffset(150, 750);
        contentStream.showText("DIGITRANS-MADA");
        contentStream.endText();
        
      
        contentStream.beginText();
        contentStream.setFont(font, 14);
        contentStream.newLineAtOffset(170, 720);
        contentStream.showText("Votre billet de reservation");
        contentStream.endText();
        
       
        contentStream.moveTo(50, 700);
        contentStream.lineTo(550, 700);
        contentStream.stroke();
        
      
        float y = 660;
        float espacement = 30;
        
        contentStream.beginText();
        contentStream.setFont(fontBold, 12);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Informations du passager :");
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Nom : " + reservation.getNom() + " " + reservation.getPrenom());
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Effectif : " + reservation.getEffectif() + " personne(s)");
        contentStream.endText();
        
   
        y -= espacement * 2;
        contentStream.beginText();
        contentStream.setFont(fontBold, 12);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Details du voyage :");
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Depart : " + reservation.getVilleDepart());
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Destination : " + reservation.getVilleDestination());
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Voiture attribuee : N°" + reservation.getVoitureId());
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Heure de depart : " + reservation.getHeureDepart());
        contentStream.endText();
        
        y -= espacement;
        contentStream.beginText();
        contentStream.setFont(font, 11);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Date de reservation : " + reservation.getDateReservation());
        contentStream.endText();
        
        
        y -= espacement * 2;
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("Prix total : " + reservation.getPrixTotal() + " Ariary");
        contentStream.endText();
        
        
        y -= espacement * 2;
        contentStream.beginText();
        contentStream.setFont(fontBold, 14);
        contentStream.newLineAtOffset(50, y);
        contentStream.showText("N° Reservation : #" + reservation.getId());
        contentStream.endText();
        
        
        contentStream.beginText();
        contentStream.setFont(font, 9);
        contentStream.newLineAtOffset(150, 50);
        contentStream.showText("Merci d'avoir choisi DigiTrans-Mada. Bon voyage !");
        contentStream.endText();
        
        
        contentStream.close();
        
       
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        document.save(baos);
        document.close();
        
        return baos.toByteArray();
    }
}
