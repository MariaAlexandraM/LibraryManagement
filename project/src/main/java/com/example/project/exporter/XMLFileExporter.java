package com.example.project.exporter;


import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

import java.io.StringWriter;
import java.time.LocalDate;
import java.util.List;

public class XMLFileExporter implements FileExporter {

    @Override
    public String exportData(Object object) {
        String xmlContent = null;
        try {
            JAXBContext jaxbContext = JAXBContext.newInstance(object.getClass());
            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();

            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);

            StringWriter sw = new StringWriter();

            if (object instanceof List) {
                List<?> list = (List<?>) object;
                for (Object item : list) {
                    jaxbMarshaller.marshal(item, sw);
                }
            } else {
                if (object.getClass().equals(LocalDate.class)) {
                    System.out.println("inainte: " + object + " " + object.getClass());
                    object = object.toString();
                    System.out.println("dupa: " + object + " " + object.getClass());
                }
                jaxbMarshaller.marshal(object, sw);
            }
            xmlContent = sw.toString();
        } catch (JAXBException e) {
            e.printStackTrace();
        }

        return xmlContent;
    }

}