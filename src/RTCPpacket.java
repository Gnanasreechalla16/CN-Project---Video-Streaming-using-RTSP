import java.util.*;
import java.nio.*;
class RTCPpacket {
 final static int HEADER_SIZE = 8;
 final static int BODY_SIZE = 24;
public int Version;
 public int Padding;
 public int RC; 
 public int PayloadType;
 public int length;
 public int Ssrc;
 public float fractionLost;
 public int cumLost;
 public int highSeqNb;
 public int jitter;
 public int LSR;
 public int DLSR;
public byte[] header; //Bitstream of header
public byte[] body; //Bitstream of the body
 // Constructor from field values
 public RTCPpacket(float fractionLost, int cumLost, int highSeqNb) {
 Version = 2;
 Padding = 0;
 RC = 1;
 PayloadType = 201;
 length = 32;
 //Other fields not used
 this.fractionLost = fractionLost;
 this.cumLost = cumLost;
 this.highSeqNb = highSeqNb;
 //Construct the bitstreams
 header = new byte[HEADER_SIZE];
 body = new byte[BODY_SIZE];
 header[0] = (byte)(Version << 6 | Padding << 5 | RC);
 header[1] = (byte)(PayloadType & 0xFF);
 header[2] = (byte)(length >> 8);
 header[3] = (byte)(length & 0xFF); 
 header[4] = (byte)(Ssrc >> 24);
 header[5] = (byte)(Ssrc >> 16);
 header[6] = (byte)(Ssrc >> 8);
 header[7] = (byte)(Ssrc & 0xFF);
ByteBuffer bb = ByteBuffer.wrap(body);
bb.putFloat(fractionLost);
bb.putInt(cumLost);
bb.putInt(highSeqNb);
 }
 // Constructor from bit stream
 public RTCPpacket(byte[] packet, int packet_size) {
 header = new byte[HEADER_SIZE];
 body = new byte[BODY_SIZE];
 System.arraycopy(packet, 0, header, 0, HEADER_SIZE);
 System.arraycopy(packet, HEADER_SIZE, body, 0, BODY_SIZE);
 // Parse header fields
 Version = (header[0] & 0xFF) >> 6;
 PayloadType = header[1] & 0xFF;
 length = (header[3] & 0xFF) + ((header[2] & 0xFF) << 8);
 Ssrc = (header[7] & 0xFF) + ((header[6] & 0xFF) << 8) + ((header[5] & 0xFF) << 16) + ((header[4] & 0xFF) 
<< 24);
 // Parse body fields
 ByteBuffer bb = ByteBuffer.wrap(body); // big-endian by default
 fractionLost = bb.getFloat();
 cumLost = bb.getInt();
 highSeqNb = bb.getInt();
 }
 public int getpacket(byte[] packet)
 {
 
 System.arraycopy(header, 0, packet, 0, HEADER_SIZE);
 System.arraycopy(body, 0, packet, HEADER_SIZE, BODY_SIZE); 
 return (BODY_SIZE + HEADER_SIZE);
 }
 
 public int getlength() {
 return (BODY_SIZE + HEADER_SIZE);
 }
 public String toString() {
 return "[RTCP] Version: " + Version + ", Fraction Lost: " + fractionLost 
 + ", Cumulative Lost: " + cumLost + ", Highest Seq Num: " + highSeqNb;
 }
public static void main(String[] args){
}
}
