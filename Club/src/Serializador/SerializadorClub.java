package Serializador;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import club.Club;


public class SerializadorClub {
	
	
	private static String filepath = "Club.xml";
	
	
	
	
	public static void grabarClub(Club aGrabar) throws FileNotFoundException{
		XMLEncoder encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream(filepath)));
        encoder.writeObject(aGrabar);
        encoder.close();
	}
	
	public static Club cargarClub() throws FileNotFoundException{
		XMLDecoder decoder = new XMLDecoder(new BufferedInputStream(new FileInputStream(filepath)));
		Club ans = (Club) decoder.readObject();
		decoder.close();
		return ans;
	}

}
