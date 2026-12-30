package com.algaworks.erp.util;

import java.io.Serializable;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

public class FacesMessages implements Serializable{
	

	private static final long serialVersionUID = 1L;

	private void add(String msg, FacesMessage.Severity severity) {
		FacesMessage facesMassage = new FacesMessage(msg);
		facesMassage.setSeverity(severity);
		
		FacesContext.getCurrentInstance().addMessage(null, facesMassage);
	}
	
	public void info(String msg) {
		add(msg, FacesMessage.SEVERITY_INFO);
	}
}
