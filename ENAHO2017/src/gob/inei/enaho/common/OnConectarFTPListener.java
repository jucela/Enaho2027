package gob.inei.enaho.common;

import org.apache.commons.net.ftp.FTPClient;

public interface OnConectarFTPListener {
	void onConectar(FTPClient ftp) throws Exception;
}
