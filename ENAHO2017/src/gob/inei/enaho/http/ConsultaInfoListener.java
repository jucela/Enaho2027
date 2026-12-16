package gob.inei.enaho.http;

import gob.inei.enaho.model.domain.info.ConsultaInfo;

public interface ConsultaInfoListener {
	
    void onSuccess(ConsultaInfo info);
    void onFailure(Exception e);
}
