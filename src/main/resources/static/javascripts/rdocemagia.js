var RDoceMagia = RDoceMagia || {};

RDoceMagia.MaskMoney = (function() {
	
	function MaskMoney() {
		this.decimal = $('.js-decimal'); // Moeda
		this.amount = $('.js-amount'); // Saldo
		this.plain = $('.js-plain'); 
		this.weight = $('.js-weight'); // Peso
		this.measure = $('.js-measure'); // Comprimento (P X L X A)
	}
	
	MaskMoney.prototype.enable = function() {
		this.decimal.maskMoney({ decimal: ',', thousands: '.' });
		this.amount.maskMoney({ precision: 3, decimal: ',', thousands: '.' });
		this.plain.maskMoney({ precision: 0, decimal: ',', thousands: '.' });
		this.weight.maskMoney({ precision: 3, decimal: ',', thousands: '.' });
		this.measure.maskMoney({ precision: 2, decimal: ',', thousands: '.' });
	}
	
	return MaskMoney;
	
}());

RDoceMagia.MaskPhoneNumber = (function() {
	
	function MaskPhoneNumber() {
		this.inputPhoneNumber = $('.js-phone-number');
	}
	
	MaskPhoneNumber.prototype.enable = function() {
		var maskBehavior = function (val) {
		  return val.replace(/\D/g, '').length === 11 ? '(00) 00000-0000' : '(00) 0000-00009';
		};
		
		var options = {
		  onKeyPress: function(val, e, field, options) {
		      field.mask(maskBehavior.apply({}, arguments), options);
		    }
		};
		
		this.inputPhoneNumber.mask(maskBehavior, options);
	}
	
	return MaskPhoneNumber;
	
}());

RDoceMagia.MaskCep = (function() {
	
	function MaskCep() {
		this.inputCep = $('.js-cep');
	}
	
	MaskCep.prototype.enable = function() {
		this.inputCep.mask("00.000-000");
	}
	
	return MaskCep;
	
}());


RDoceMagia.MaskDate = (function() {
	
	function MaskDate() {
		this.inputDate = $('.js-date');
	}
	
	MaskDate.prototype.enable = function() {
		this.inputDate.mask('00/00/0000');
		this.inputDate.datepicker({
			orientation: 'bottom',
			language: 'pt-BR',
			autoclose: true
		});
	}
	
	return MaskDate;
	
}());

RDoceMagia.Security = (function() {
	
	function Security() {
		this.token = $('input[name=_csrf]').val();
		this.header = $('input[name=_csrf_header]').val();
	}
	
	Security.prototype.enable = function() {
		$(document).ajaxSend(function(event, jqxhr, settings) {
			jqxhr.setRequestHeader(this.header, this.token);
		}.bind(this));
	}
	
	return Security;
	
}());


RDoceMagia.formatarMoeda = function(valor) {
	numeral.language('pt-br');
	return numeral(valor).format('0,0.00');
}

RDoceMagia.recuperarValor = function(valorFormatado) {
	numeral.language('pt-br');
	return numeral().unformat(valorFormatado);
}

$(function() {
	var maskMoney = new RDoceMagia.MaskMoney();
	maskMoney.enable();
	
	var maskPhoneNumber = new RDoceMagia.MaskPhoneNumber();
	maskPhoneNumber.enable();

	var maskCep = new RDoceMagia.MaskCep();
	maskCep.enable();
	
	var maskDate = new RDoceMagia.MaskDate();
	maskDate.enable();
	
//	var security = new RDoceMagia.Security();
//	security.enable();
	
});