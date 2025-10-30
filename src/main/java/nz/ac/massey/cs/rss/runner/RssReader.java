package nz.ac.massey.cs.rss.runner;

import nz.ac.massey.cs.sdc.parsers.*;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.namespace.QName;
import java.io.File;

public class RssReader {
    public static void main(String[] args) throws Exception {
        JAXBContext ctx = JAXBContext.newInstance(Rss.class);
        Rss rss = (Rss) ctx.createUnmarshaller().unmarshal(new File("media-technology.xml"));

        for (RssItem it : rss.getChannel().getItem()) {
            String title = "";
            String desc = "";
            String link = "";

            for (Object o : it.getTitleOrDescriptionOrLink()) {
                if (o instanceof JAXBElement) {
                    JAXBElement<?> e = (JAXBElement<?>) o;
                    QName name = e.getName();
                    if ("title".equals(name.getLocalPart()))       title = (String) e.getValue();
                    if ("description".equals(name.getLocalPart())) desc  = (String) e.getValue();
                    if ("link".equals(name.getLocalPart()))        link  = (String) e.getValue();
                }
            }

            System.out.println("title:" + title);
            System.out.println("description:" + desc);
            System.out.println("link:" + link);
            System.out.println();
        }
    }
}