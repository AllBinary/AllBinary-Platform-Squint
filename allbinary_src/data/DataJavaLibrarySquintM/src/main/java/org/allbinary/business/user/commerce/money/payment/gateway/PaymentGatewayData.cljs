;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.business.user.commerce.money.payment.gateway

(ns PaymentGatewayData (:require-macros [JR]))

(JR/register 'PaymentGatewayData nil '[])

(def jsv_CRYPTNUM (atom 0))
(def jsv_ID (atom nil))
(def jsv_NAME (atom nil))
(def jsv_VALUE (atom nil))
(def jsv_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE (atom nil))
(def jsv_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE (atom nil))
(def jsv_MODE (atom nil))
(def jsv_SERVERPROTOCOL (atom nil))
(def jsv_SERVER (atom nil))
(def jsv_SERVERPORT (atom nil))
(def jsv_SERVERPATH (atom nil))
(def jsv_TESTPROTOCOL (atom nil))
(def jsv_TESTSERVER (atom nil))
(def jsv_TESTPORT (atom nil))
(def jsv_TESTPATH (atom nil))
(def jsv_TIMEOUT (atom nil))
(def jsv_PROXYPROTOCOL (atom nil))
(def jsv_PROXYSERVER (atom nil))
(def jsv_PROXYPATH (atom nil))
(def jsv_PROXYUSERNAME (atom nil))
(def jsv_PROXYPASSWORD (atom nil))
(def jsv_PROXYPORT (atom nil))
(def jsv_PROXYTIMEOUT (atom nil))
(def jsv_SPECIAL1 (atom nil))
(def jsv_SPECIAL2 (atom nil))
(def jsv_SPECIAL3 (atom nil))
(def jsv_SPECIAL4 (atom nil))
(def jsv_SPECIAL5 (atom nil))
(def jsv_SPECIAL6 (atom nil))
(def jsv_SPECIAL7 (atom nil))
(def jsv_SPECIAL8 (atom nil))
(def jsv_SPECIAL9 (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CRYPTNUM [] (JR/ensure-init jclinit-state jclinit) @jsv_CRYPTNUM)
(defn jstatic_set_CRYPTNUM [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CRYPTNUM v))
(defn jstatic_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_ID)
(defn jstatic_set_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ID v))
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))
(defn jstatic_VALUE [] (JR/ensure-init jclinit-state jclinit) @jsv_VALUE)
(defn jstatic_set_VALUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_VALUE v))
(defn jstatic_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE [] (JR/ensure-init jclinit-state jclinit) @jsv_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE)
(defn jstatic_set_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE v))
(defn jstatic_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE [] (JR/ensure-init jclinit-state jclinit) @jsv_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE)
(defn jstatic_set_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE v))
(defn jstatic_MODE [] (JR/ensure-init jclinit-state jclinit) @jsv_MODE)
(defn jstatic_set_MODE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MODE v))
(defn jstatic_SERVERPROTOCOL [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVERPROTOCOL)
(defn jstatic_set_SERVERPROTOCOL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVERPROTOCOL v))
(defn jstatic_SERVER [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVER)
(defn jstatic_set_SERVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVER v))
(defn jstatic_SERVERPORT [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVERPORT)
(defn jstatic_set_SERVERPORT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVERPORT v))
(defn jstatic_SERVERPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_SERVERPATH)
(defn jstatic_set_SERVERPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SERVERPATH v))
(defn jstatic_TESTPROTOCOL [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTPROTOCOL)
(defn jstatic_set_TESTPROTOCOL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTPROTOCOL v))
(defn jstatic_TESTSERVER [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTSERVER)
(defn jstatic_set_TESTSERVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTSERVER v))
(defn jstatic_TESTPORT [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTPORT)
(defn jstatic_set_TESTPORT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTPORT v))
(defn jstatic_TESTPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_TESTPATH)
(defn jstatic_set_TESTPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TESTPATH v))
(defn jstatic_TIMEOUT [] (JR/ensure-init jclinit-state jclinit) @jsv_TIMEOUT)
(defn jstatic_set_TIMEOUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TIMEOUT v))
(defn jstatic_PROXYPROTOCOL [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYPROTOCOL)
(defn jstatic_set_PROXYPROTOCOL [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYPROTOCOL v))
(defn jstatic_PROXYSERVER [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYSERVER)
(defn jstatic_set_PROXYSERVER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYSERVER v))
(defn jstatic_PROXYPATH [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYPATH)
(defn jstatic_set_PROXYPATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYPATH v))
(defn jstatic_PROXYUSERNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYUSERNAME)
(defn jstatic_set_PROXYUSERNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYUSERNAME v))
(defn jstatic_PROXYPASSWORD [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYPASSWORD)
(defn jstatic_set_PROXYPASSWORD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYPASSWORD v))
(defn jstatic_PROXYPORT [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYPORT)
(defn jstatic_set_PROXYPORT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYPORT v))
(defn jstatic_PROXYTIMEOUT [] (JR/ensure-init jclinit-state jclinit) @jsv_PROXYTIMEOUT)
(defn jstatic_set_PROXYTIMEOUT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PROXYTIMEOUT v))
(defn jstatic_SPECIAL1 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL1)
(defn jstatic_set_SPECIAL1 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL1 v))
(defn jstatic_SPECIAL2 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL2)
(defn jstatic_set_SPECIAL2 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL2 v))
(defn jstatic_SPECIAL3 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL3)
(defn jstatic_set_SPECIAL3 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL3 v))
(defn jstatic_SPECIAL4 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL4)
(defn jstatic_set_SPECIAL4 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL4 v))
(defn jstatic_SPECIAL5 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL5)
(defn jstatic_set_SPECIAL5 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL5 v))
(defn jstatic_SPECIAL6 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL6)
(defn jstatic_set_SPECIAL6 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL6 v))
(defn jstatic_SPECIAL7 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL7)
(defn jstatic_set_SPECIAL7 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL7 v))
(defn jstatic_SPECIAL8 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL8)
(defn jstatic_set_SPECIAL8 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL8 v))
(defn jstatic_SPECIAL9 [] (JR/ensure-init jclinit-state jclinit) @jsv_SPECIAL9)
(defn jstatic_set_SPECIAL9 [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SPECIAL9 v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CRYPTNUM 5)
    (reset! jsv_ID (PaymentGatewayData/jnew_1 "PAYMENTGATEWAY_ID"))
    (reset! jsv_NAME (PaymentGatewayData/jnew_1 "PAYMENTGATEWAY_NAME"))
    (reset! jsv_VALUE (PaymentGatewayData/jnew_1 "PAYMENTGATEWAY_VALUE"))
    (reset! jsv_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE (PaymentGatewayData/jnew_1 "PAYMENTGATEWAY_PAYMENTTRANSACTIONINTERFACEFACTORYINTERFACE"))
    (reset! jsv_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE (PaymentGatewayData/jnew_1 "PAYMENTGATEWAY_PAYMENTPROCESSORINTERFACEFACTORYINTERFACE"))
    (reset! jsv_MODE (PaymentGatewayData/jnew_1 "MODE"))
    (reset! jsv_SERVERPROTOCOL (PaymentGatewayData/jnew_1 "SERVERPROTOCOL"))
    (reset! jsv_SERVER (PaymentGatewayData/jnew_1 "SERVER"))
    (reset! jsv_SERVERPORT (PaymentGatewayData/jnew_1 "SERVERPORT"))
    (reset! jsv_SERVERPATH (PaymentGatewayData/jnew_1 "SERVERPATH"))
    (reset! jsv_TESTPROTOCOL (PaymentGatewayData/jnew_1 "TESTSERVERPROTOCOL"))
    (reset! jsv_TESTSERVER (PaymentGatewayData/jnew_1 "TESTSERVER"))
    (reset! jsv_TESTPORT (PaymentGatewayData/jnew_1 "TESTPORT"))
    (reset! jsv_TESTPATH (PaymentGatewayData/jnew_1 "TESTSERVERPATH"))
    (reset! jsv_TIMEOUT (PaymentGatewayData/jnew_1 "TIMEOUT"))
    (reset! jsv_PROXYPROTOCOL (PaymentGatewayData/jnew_1 "PROXYPROTOCOL"))
    (reset! jsv_PROXYSERVER (PaymentGatewayData/jnew_1 "PROXYSERVER"))
    (reset! jsv_PROXYPATH (PaymentGatewayData/jnew_1 "PROXYPATH"))
    (reset! jsv_PROXYUSERNAME (PaymentGatewayData/jnew_1 "PROXYUSERNAME"))
    (reset! jsv_PROXYPASSWORD (PaymentGatewayData/jnew_1 "PROXYPASSWORD"))
    (reset! jsv_PROXYPORT (PaymentGatewayData/jnew_1 "PROXYPORT"))
    (reset! jsv_PROXYTIMEOUT (PaymentGatewayData/jnew_1 "PROXYTIMEOUT"))
    (reset! jsv_SPECIAL1 (PaymentGatewayData/jnew_1 "SPECIAL1"))
    (reset! jsv_SPECIAL2 (PaymentGatewayData/jnew_1 "SPECIAL2"))
    (reset! jsv_SPECIAL3 (PaymentGatewayData/jnew_1 "SPECIAL3"))
    (reset! jsv_SPECIAL4 (PaymentGatewayData/jnew_1 "SPECIAL4"))
    (reset! jsv_SPECIAL5 (PaymentGatewayData/jnew_1 "SPECIAL5"))
    (reset! jsv_SPECIAL6 (PaymentGatewayData/jnew_1 "SPECIAL6"))
    (reset! jsv_SPECIAL7 (PaymentGatewayData/jnew_1 "SPECIAL7"))
    (reset! jsv_SPECIAL8 (PaymentGatewayData/jnew_1 "SPECIAL8"))
    (reset! jsv_SPECIAL9 (PaymentGatewayData/jnew_1 "SPECIAL9"))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :key nil)
  this)

    
(defn jinit_1 [this p_value]
  (let [ l_value (volatile! p_value)]
    nil (jinitfields this)
        (JR/fset this :key @l_value))
  this)

(defn jnew_1 [p_value ]
  (let [o (JR/alloc 'PaymentGatewayData)] (jinit_1 o p_value) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/fget this :key)))



