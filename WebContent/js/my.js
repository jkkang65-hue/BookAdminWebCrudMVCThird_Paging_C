function myDel() {
	var fm = document.form;
	alert("삭제 선택");
	
	if (confirm("정말 삭제하겠습니까?") == true) {
		fm.action = "DelPro.do";
		fm.method = "post";
		
		fm.submit();
	}
	
	return true;
}

function myUpdate() {
	var fm = document.form;
	
	fm.action = "UpdateForm.do";
	fm.metehod = "post";
	
	fm.submit();
}

function validUpdate() {
	
//	if(document.update_form.code.value == "") {
//		alert("코드를 입력하세요");
//		document.update_form.title.focus();
//		return false;
//	}
	
	if (document.update_form.title.value == "") {
		alert("제목을 입력하세요");
		document.update_form.title.focus();
		return false;
	}
	
	if (document.update_form.writer.value == "") {
		alert("저자를 입력하세요");
		document.update_form.writer.focus();
		return false;
	}
	
	if (document.update_form.tel.value == "") {
		//디버깅용도 alert()
//		alert("핸드폰번호 체크");
		
		
		alert("핸드폰번호를 입력하세요");
		document.update_form.tel.focus();

		return false;
	}
	
    if (validateSmartPhone(document.update_form.tel.value) == false) {
//    	alert("핸드폰 정규식 체크");
    	
    	alert("전화번호 형식이 맞지 않습니다.\nex) 010-1234-5678");

    	document.update_form.tel.focus();
	       
    	return false;
    }
    
    if (validateSmartEmail(document.update_form.email.value) == false) {
    	
    	alert("이메일 형식이 맞지 않습니다.\nex) asdf@asdf.com");

    	document.update_form.email.focus();
	       
    	return false;
    }
		
	
	if (document.update_form.price.value == "") {
		alert("가격을 입력하세요");
		document.update_form.price.focus();
		return false;
	}
	
	if (isNaN(document.update_form.price.value) == true) {
		var val = document.update_form.price.value;
		
		alert("숫자를 입력하세요 : " + val);
		document.update_form.price.focus();
		return false;
	}
}

function validateSmartPhone(tel)
{
	var regExp = /^(01[016789]{1}|070|02|0[3-9]{1}[0-9]{1})-[0-9]{3,4}-[0-9]{4}$/;

	return regExp.test(tel);
}

function validateSmartEmail(email) 
{
	var regExp =  /^([\w-]+(?:\.[\w-]+)*)@((?:[\w-]+\.)*\w[\w-]{0,66})\.([a-z]{2,6}(?:\.[a-z]{2})?)$/i;
	   
	return regExp.test(email);
}

function goPage(pages, lines, sortItem, sortMethod, keyfield, keyword, compare) {
	
	//alert("####");
	
	var url = 'index.do';
	
	url += '?' + "pages=" + pages + "&lines=" + lines + "&sort_item=" + sortItem + "&sort_method=" + sortMethod + "&keyfield=" + keyfield + "&keyword=" + keyword + "&compare=" + compare;
	
	//alert("url = " + url);
	
	location.href = url;	
}

function goPage(pages, lines, sortItem, sortMethod, keyfield, keyword, compare) {
	
	//alert("####");
	
	//var url = 'index.do';
	var url = "BookList.do";
	
	url += '?' + "pages=" + pages + "&lines=" + lines + "&sort_item=" + sortItem + "&sort_method=" + sortMethod + "&keyfield=" + keyfield + "&keyword=" + keyword + "&compare=" + compare;
	
	//alert("url = " + url);
	
	location.href = url;	
}