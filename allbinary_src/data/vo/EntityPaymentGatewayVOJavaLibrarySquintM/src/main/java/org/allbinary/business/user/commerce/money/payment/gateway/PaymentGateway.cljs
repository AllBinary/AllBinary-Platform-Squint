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

(ns PaymentGateway (:require-macros [JR]))

(JR/register 'PaymentGateway nil '[PaymentGatewayInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :storeName nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :enable nil)
  (JR/fdefault this :paymentMethod nil)
  (JR/fdefault this :mode nil)
  (JR/fdefault this :testProtocol nil)
  (JR/fdefault this :testServer nil)
  (JR/fdefault this :testPort nil)
  (JR/fdefault this :testPath nil)
  (JR/fdefault this :serverProtocol nil)
  (JR/fdefault this :server nil)
  (JR/fdefault this :serverPort nil)
  (JR/fdefault this :serverPath nil)
  (JR/fdefault this :timeout nil)
  (JR/fdefault this :userName nil)
  (JR/fdefault this :password nil)
  (JR/fdefault this :proxyProtocol nil)
  (JR/fdefault this :proxyServer nil)
  (JR/fdefault this :proxyPort nil)
  (JR/fdefault this :proxyPath nil)
  (JR/fdefault this :proxyUserName nil)
  (JR/fdefault this :proxyPassword nil)
  (JR/fdefault this :proxyTimeout nil)
  (JR/fdefault this :special1 nil)
  (JR/fdefault this :special2 nil)
  (JR/fdefault this :special3 nil)
  (JR/fdefault this :special4 nil)
  (JR/fdefault this :special5 nil)
  (JR/fdefault this :special6 nil)
  (JR/fdefault this :special7 nil)
  (JR/fdefault this :special8 nil)
  (JR/fdefault this :special9 nil)
  (JR/fdefault this :lastModified nil)
  (JR/fdefault this :timeEntered nil)
  this)

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'PaymentGateway)] (jinit_1 o p_hashMap) o))

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap) l_stringUtil (volatile! nil) l_empty (volatile! nil)]
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (vreset! l_empty (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :storeName (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))
        (JR/fset this :name (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME"))))
        (JR/fset this :enable (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE)))))
        (JR/fset this :paymentMethod (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentData "METHOD")))))
        (JR/fset this :mode (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "MODE")))))
        (JR/fset this :testProtocol (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPROTOCOL")))))
        (JR/fset this :testServer (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTSERVER")))))
        (JR/fset this :testPort (JR/invoke @l_stringUtil :jm_getNonNull_1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPORT")))))
        (JR/fset this :testPath (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPATH"))))
        (if (nil? (JR/fget this :testPath))
            (do
            (JR/fset this :testPath @l_empty)))
        (JR/fset this :serverProtocol (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPROTOCOL"))))
        (if (nil? (JR/fget this :serverProtocol))
            (do
            (JR/fset this :serverProtocol @l_empty)))
        (JR/fset this :server (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVER"))))
        (if (nil? (JR/fget this :server))
            (do
            (JR/fset this :server @l_empty)))
        (JR/fset this :serverPort (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPORT"))))
        (if (nil? (JR/fget this :serverPort))
            (do
            (JR/fset this :serverPort @l_empty)))
        (JR/fset this :serverPath (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPATH"))))
        (if (nil? (JR/fget this :serverPath))
            (do
            (JR/fset this :serverPath @l_empty)))
        (JR/fset this :userName (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserData "USERNAME"))))
        (if (nil? (JR/fget this :userName))
            (do
            (JR/fset this :userName @l_empty)))
        (JR/fset this :password (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserData "PASSWORD"))))
        (if (nil? (JR/fget this :password))
            (do
            (JR/fset this :password @l_empty)))
        (JR/fset this :timeout (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "TIMEOUT"))))
        (if (nil? (JR/fget this :timeout))
            (do
            (JR/fset this :timeout @l_empty)))
        (JR/fset this :proxyProtocol (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPROTOCOL"))))
        (if (nil? (JR/fget this :proxyProtocol))
            (do
            (JR/fset this :proxyProtocol @l_empty)))
        (JR/fset this :proxyServer (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYSERVER"))))
        (if (nil? (JR/fget this :proxyServer))
            (do
            (JR/fset this :proxyServer @l_empty)))
        (JR/fset this :proxyPort (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPORT"))))
        (if (nil? (JR/fget this :proxyPort))
            (do
            (JR/fset this :proxyPort @l_empty)))
        (JR/fset this :proxyPath (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPATH"))))
        (if (nil? (JR/fget this :proxyPath))
            (do
            (JR/fset this :proxyPath @l_empty)))
        (JR/fset this :proxyUserName (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYUSERNAME"))))
        (if (nil? (JR/fget this :proxyUserName))
            (do
            (JR/fset this :proxyUserName @l_empty)))
        (JR/fset this :proxyPassword (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPASSWORD"))))
        (if (nil? (JR/fget this :proxyPassword))
            (do
            (JR/fset this :proxyPassword @l_empty)))
        (JR/fset this :proxyTimeout (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYTIMEOUT"))))
        (if (nil? (JR/fget this :proxyTimeout))
            (do
            (JR/fset this :proxyTimeout @l_empty)))
        (JR/fset this :special1 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1"))))
        (if (nil? (JR/fget this :special1))
            (do
            (JR/fset this :special1 @l_empty)))
        (JR/fset this :special2 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2"))))
        (if (nil? (JR/fget this :special2))
            (do
            (JR/fset this :special2 @l_empty)))
        (JR/fset this :special3 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3"))))
        (if (nil? (JR/fget this :special3))
            (do
            (JR/fset this :special3 @l_empty)))
        (JR/fset this :special4 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4"))))
        (if (nil? (JR/fget this :special4))
            (do
            (JR/fset this :special4 @l_empty)))
        (JR/fset this :special5 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5"))))
        (if (nil? (JR/fget this :special5))
            (do
            (JR/fset this :special5 @l_empty)))
        (JR/fset this :special6 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6"))))
        (if (nil? (JR/fget this :special6))
            (do
            (JR/fset this :special6 @l_empty)))
        (JR/fset this :special7 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7"))))
        (if (nil? (JR/fget this :special7))
            (do
            (JR/fset this :special7 @l_empty)))
        (JR/fset this :special8 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8"))))
        (if (nil? (JR/fget this :special8))
            (do
            (JR/fset this :special8 @l_empty)))
        (JR/fset this :special9 (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL9"))))
        (if (nil? (JR/fget this :special9))
            (do
            (JR/fset this :special9 @l_empty)))
        (JR/fset this :lastModified (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED))))
        (if (nil? (JR/fget this :lastModified))
            (do
            (JR/fset this :lastModified @l_empty)))
        (JR/fset this :timeEntered (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED))))
        (if (nil? (JR/fget this :timeEntered))
            (do
            (JR/fset this :timeEntered @l_empty)))))
(JR/signature 'PaymentGateway :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/fget this :storeName)))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_getEnable_0 [this]
  (let []
        (JR/fget this :enable)))

    
(defn jm_getPaymentMethod_0 [this]
  (let []
        (JR/fget this :paymentMethod)))

    
(defn jm_getMode_0 [this]
  (let []
        (JR/fget this :mode)))

    
(defn jm_getTestProtocol_0 [this]
  (let []
        (JR/fget this :testProtocol)))

    
(defn jm_getTestServer_0 [this]
  (let []
        (JR/fget this :testServer)))

    
(defn jm_getTestPort_0 [this]
  (let []
        (JR/fget this :testPort)))

    
(defn jm_getTestPath_0 [this]
  (let []
        (JR/fget this :testPath)))

    
(defn jm_getServerProtocol_0 [this]
  (let []
        (JR/fget this :serverProtocol)))

    
(defn jm_getServer_0 [this]
  (let []
        (JR/fget this :server)))

    
(defn jm_getServerPort_0 [this]
  (let []
        (JR/fget this :serverPort)))

    
(defn jm_getServerPath_0 [this]
  (let []
        (JR/fget this :serverPath)))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/fget this :userName)))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/fget this :password)))

    
(defn jm_getProxyProtocol_0 [this]
  (let []
        (JR/fget this :proxyProtocol)))

    
(defn jm_getProxyServer_0 [this]
  (let []
        (JR/fget this :proxyServer)))

    
(defn jm_getProxyPath_0 [this]
  (let []
        (JR/fget this :proxyPath)))

    
(defn jm_getProxyPort_0 [this]
  (let []
        (JR/fget this :proxyPort)))

    
(defn jm_getProxyUserName_0 [this]
  (let []
        (JR/fget this :proxyUserName)))

    
(defn jm_getProxyPassword_0 [this]
  (let []
        (JR/fget this :proxyPassword)))

    
(defn jm_getTimeout_0 [this]
  (let []
        (JR/fget this :timeout)))

    
(defn jm_getProxyTimeout_0 [this]
  (let []
        (JR/fget this :proxyTimeout)))

    
(defn jm_getSpecial1_0 [this]
  (let []
        (JR/fget this :special1)))

    
(defn jm_getSpecial2_0 [this]
  (let []
        (JR/fget this :special2)))

    
(defn jm_getSpecial3_0 [this]
  (let []
        (JR/fget this :special3)))

    
(defn jm_getSpecial4_0 [this]
  (let []
        (JR/fget this :special4)))

    
(defn jm_getSpecial5_0 [this]
  (let []
        (JR/fget this :special5)))

    
(defn jm_getSpecial6_0 [this]
  (let []
        (JR/fget this :special6)))

    
(defn jm_getSpecial7_0 [this]
  (let []
        (JR/fget this :special7)))

    
(defn jm_getSpecial8_0 [this]
  (let []
        (JR/fget this :special8)))

    
(defn jm_getSpecial9_0 [this]
  (let []
        (JR/fget this :special9)))

    
(defn jm_getLastModified_0 [this]
  (let []
        (JR/fget this :lastModified)))

    
(defn jm_getTimeEntered_0 [this]
  (let []
        (JR/fget this :timeEntered)))

    
(defn jm_setEnable_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :enable @l_value)))
(JR/signature 'PaymentGateway :jm_setEnable_1 "Ljava/lang/String;" 'jm_setEnable_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :storeName @l_value)))
(JR/signature 'PaymentGateway :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'PaymentGateway :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setPaymentMethod_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :paymentMethod @l_value)))
(JR/signature 'PaymentGateway :jm_setPaymentMethod_1 "Ljava/lang/String;" 'jm_setPaymentMethod_1)

    
(defn jm_setMode_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :mode @l_value)))
(JR/signature 'PaymentGateway :jm_setMode_1 "Ljava/lang/String;" 'jm_setMode_1)

    
(defn jm_setTestProtocol_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testProtocol @l_value)))
(JR/signature 'PaymentGateway :jm_setTestProtocol_1 "Ljava/lang/String;" 'jm_setTestProtocol_1)

    
(defn jm_setTestServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testServer @l_value)))
(JR/signature 'PaymentGateway :jm_setTestServer_1 "Ljava/lang/String;" 'jm_setTestServer_1)

    
(defn jm_setTestPort_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testPort @l_value)))
(JR/signature 'PaymentGateway :jm_setTestPort_1 "Ljava/lang/String;" 'jm_setTestPort_1)

    
(defn jm_setTestPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :testPath @l_value)))
(JR/signature 'PaymentGateway :jm_setTestPath_1 "Ljava/lang/String;" 'jm_setTestPath_1)

    
(defn jm_setServerProtocol_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :serverProtocol @l_value)))
(JR/signature 'PaymentGateway :jm_setServerProtocol_1 "Ljava/lang/String;" 'jm_setServerProtocol_1)

    
(defn jm_setServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :server @l_value)))
(JR/signature 'PaymentGateway :jm_setServer_1 "Ljava/lang/String;" 'jm_setServer_1)

    
(defn jm_setServerPort_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :serverPort @l_value)))
(JR/signature 'PaymentGateway :jm_setServerPort_1 "Ljava/lang/String;" 'jm_setServerPort_1)

    
(defn jm_setServerPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :serverPath @l_value)))
(JR/signature 'PaymentGateway :jm_setServerPath_1 "Ljava/lang/String;" 'jm_setServerPath_1)

    
(defn jm_setTimeout_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :timeout @l_value)))
(JR/signature 'PaymentGateway :jm_setTimeout_1 "Ljava/lang/String;" 'jm_setTimeout_1)

    
(defn jm_setUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :userName @l_value)))
(JR/signature 'PaymentGateway :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :password @l_value)))
(JR/signature 'PaymentGateway :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setProxyProtocol_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyProtocol @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyProtocol_1 "Ljava/lang/String;" 'jm_setProxyProtocol_1)

    
(defn jm_setProxyServer_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyServer @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyServer_1 "Ljava/lang/String;" 'jm_setProxyServer_1)

    
(defn jm_setProxyPort_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyPort @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyPort_1 "Ljava/lang/String;" 'jm_setProxyPort_1)

    
(defn jm_setProxyPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyPath @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyPath_1 "Ljava/lang/String;" 'jm_setProxyPath_1)

    
(defn jm_setProxyUserName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyUserName @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyUserName_1 "Ljava/lang/String;" 'jm_setProxyUserName_1)

    
(defn jm_setProxyPassword_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyPassword @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyPassword_1 "Ljava/lang/String;" 'jm_setProxyPassword_1)

    
(defn jm_setProxyTimeout_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :proxyTimeout @l_value)))
(JR/signature 'PaymentGateway :jm_setProxyTimeout_1 "Ljava/lang/String;" 'jm_setProxyTimeout_1)

    
(defn jm_setSpecial1_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special1 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial1_1 "Ljava/lang/String;" 'jm_setSpecial1_1)

    
(defn jm_setSpecial2_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special2 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial2_1 "Ljava/lang/String;" 'jm_setSpecial2_1)

    
(defn jm_setSpecial3_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special3 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial3_1 "Ljava/lang/String;" 'jm_setSpecial3_1)

    
(defn jm_setSpecial4_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special4 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial4_1 "Ljava/lang/String;" 'jm_setSpecial4_1)

    
(defn jm_setSpecial5_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special5 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial5_1 "Ljava/lang/String;" 'jm_setSpecial5_1)

    
(defn jm_setSpecial6_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special6 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial6_1 "Ljava/lang/String;" 'jm_setSpecial6_1)

    
(defn jm_setSpecial7_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special7 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial7_1 "Ljava/lang/String;" 'jm_setSpecial7_1)

    
(defn jm_setSpecial8_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special8 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial8_1 "Ljava/lang/String;" 'jm_setSpecial8_1)

    
(defn jm_setSpecial9_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :special9 @l_value)))
(JR/signature 'PaymentGateway :jm_setSpecial9_1 "Ljava/lang/String;" 'jm_setSpecial9_1)

    
(defn jm_setLastModified_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :lastModified @l_value)))
(JR/signature 'PaymentGateway :jm_setLastModified_1 "Ljava/lang/String;" 'jm_setLastModified_1)

    
(defn jm_setTimeEntered_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :timeEntered @l_value)))
(JR/signature 'PaymentGateway :jm_setTimeEntered_1 "Ljava/lang/String;" 'jm_setTimeEntered_1)

    
(defn jm_toHashMap_0 [this]
  (let []
        (JR/invoke this :jm_toHashMap_1 true)))

    
(defn jm_toHashMap_1 [this p_isEncrypted]
  (let [ l_isEncrypted (volatile! p_isEncrypted) l_paymentGatewayHashMap (volatile! nil) l_superCrypt (volatile! nil)]
        (vreset! l_paymentGatewayHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/fget this :enable))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)) (JR/fget this :storeName))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) (JR/invoke this :jm_getName_0))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentData "METHOD")) (JR/fget this :paymentMethod))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "MODE")) (JR/fget this :mode))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPROTOCOL")) (JR/fget this :testProtocol))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTSERVER")) (JR/fget this :testServer))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPORT")) (JR/fget this :testPort))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "TESTPATH")) (JR/fget this :testPath))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPROTOCOL")) (JR/fget this :serverProtocol))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVER")) (JR/fget this :server))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPORT")) (JR/fget this :serverPort))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SERVERPATH")) (JR/fget this :serverPath))
        (if @l_isEncrypted
            (do
            (vreset! l_superCrypt (SuperCrypt/jnew_1 (JR/sget 'PaymentGatewayData "CRYPTNUM")))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "USERNAME")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :userName)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "PASSWORD")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :password))))
            (do
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "USERNAME")) (JR/fget this :userName))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'UserData "PASSWORD")) (JR/fget this :password))))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "TIMEOUT")) (JR/fget this :timeout))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPROTOCOL")) (JR/fget this :proxyProtocol))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYSERVER")) (JR/fget this :proxyServer))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPORT")) (JR/fget this :proxyPort))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPATH")) (JR/fget this :proxyPath))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYUSERNAME")) (JR/fget this :proxyUserName))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYPASSWORD")) (JR/fget this :proxyPassword))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "PROXYTIMEOUT")) (JR/fget this :proxyTimeout))
        (if @l_isEncrypted
            (do
            (vreset! l_superCrypt (SuperCrypt/jnew_1 (JR/sget 'PaymentGatewayData "CRYPTNUM")))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special1)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special2)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special3)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special4)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special5)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special6)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special7)))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8")) (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special8))))
            (do
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL1")) (JR/fget this :special1))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL2")) (JR/fget this :special2))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL3")) (JR/fget this :special3))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL4")) (JR/fget this :special4))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL5")) (JR/fget this :special5))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL6")) (JR/fget this :special6))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL7")) (JR/fget this :special7))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL8")) (JR/fget this :special8))
            (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "SPECIAL9")) (JR/fget this :special9))))
        (JR/invoke @l_paymentGatewayHashMap :jm_put_2 (JR/to-string-of (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)) (JR/fget this :lastModified))
        @l_paymentGatewayHashMap))
(JR/signature 'PaymentGateway :jm_toHashMap_1 "Z" 'jm_toHashMap_1)

    
(defn jm_toVector_0 [this]
  (let []
        (JR/invoke this :jm_toVector_1 true)))

    
(defn jm_toVector_1 [this p_isEncrypted]
  (let [ l_isEncrypted (volatile! p_isEncrypted) l_updateVector (volatile! nil) l_superCrypt (volatile! nil)]
        (vreset! l_updateVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :enable))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :storeName))
        (JR/invoke @l_updateVector :jm_add_1 (JR/invoke this :jm_getName_0))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :paymentMethod))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :mode))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :testProtocol))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :testServer))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :testPort))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :testPath))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :serverProtocol))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :server))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :serverPort))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :serverPath))
        (if @l_isEncrypted
            (do
            (vreset! l_superCrypt (SuperCrypt/jnew_1 (JR/sget 'PaymentGatewayData "CRYPTNUM")))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :userName)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :password))))
            (do
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :userName))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :password))))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :timeout))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyProtocol))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyServer))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyPort))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyPath))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyUserName))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyPassword))
        (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :proxyTimeout))
        (if @l_isEncrypted
            (do
            (vreset! l_superCrypt (SuperCrypt/jnew_1 (JR/sget 'PaymentGatewayData "CRYPTNUM")))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special1)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special2)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special3)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special4)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special5)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special6)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special7)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special8)))
            (JR/invoke @l_updateVector :jm_add_1 (JR/invoke @l_superCrypt :jm_encrypt_1 (JR/fget this :special9))))
            (do
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special1))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special2))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special3))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special4))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special5))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special6))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special7))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special8))
            (JR/invoke @l_updateVector :jm_add_1 (JR/fget this :special9))))
        @l_updateVector))
(JR/signature 'PaymentGateway :jm_toVector_1 "Z" 'jm_toVector_1)

    
(defn jm_getKey_0 [this]
  (let []
        (PaymentGatewayPrimaryKey/jnew_2 (JR/invoke this :jm_getStoreName_0) (JR/invoke this :jm_getName_0))))



