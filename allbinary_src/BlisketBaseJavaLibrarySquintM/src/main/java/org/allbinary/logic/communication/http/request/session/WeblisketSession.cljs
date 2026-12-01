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
;; package org.allbinary.logic.communication.http.request.session

(ns WeblisketSession (:require-macros [JR]))

(JR/register 'WeblisketSession nil '[WeblisketSessionInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :session nil)
  this)

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext)]
        (jinit_2 this @l_hashMap (JR/invoke @l_pageContext :jm_getRequest_0)))
  this)

(declare jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_ jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Ljava/util/HashMap;Ljavax/servlet/jsp/PageContext;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_jsp_PageContext_]["Ljava/util/HashMap;Ljavax/servlet/http/HttpServletRequest;" jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_]] (rest jargs) jargs))

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'WeblisketSession)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jinit_2_oLjava_util_HashMap_Ljavax_servlet_http_HttpServletRequest_ [this p_hashMap p_httpServletRequest]
  (let [ l_hashMap (volatile! p_hashMap) l_httpServletRequest (volatile! p_httpServletRequest) l_propertiesHashMap (volatile! nil) l_request (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_propertiesHashMap @l_hashMap)
        (vreset! l_request @l_httpServletRequest)
        (JR/fset this :session (JR/invoke @l_request :jm_getSession_1 true))
        (if (nil? (JR/invoke this :jm_getStoreName_0))
            (do
            (JR/invoke this :jm_setStoreName_1 (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))))
  this)

    
(defn jm_getId_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getId_0)))

    
(defn jm_setPassword_1 [this p_password]
  (let [ l_password (volatile! p_password)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'UserData "PASSWORD") @l_password)))
(JR/signature 'WeblisketSession :jm_setPassword_1 "Ljava/lang/String;" 'jm_setPassword_1)

    
(defn jm_setUserName_1 [this p_userName]
  (let [ l_userName (volatile! p_userName)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'UserData "USERNAME") @l_userName)))
(JR/signature 'WeblisketSession :jm_setUserName_1 "Ljava/lang/String;" 'jm_setUserName_1)

    
(defn jm_setPaymentMethod_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")) @l_value)))
(JR/signature 'WeblisketSession :jm_setPaymentMethod_1 "Ljava/lang/String;" 'jm_setPaymentMethod_1)

    
(defn jm_setAuthenticated_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "AUTHENTICATED") (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :TRUE_STRING))))

    
(defn jm_setRole_1 [this p_aRole]
  (let [ l_aRole (volatile! p_aRole)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/to-string-of (JR/sget 'UserRoleData "NAME")) @l_aRole)))
(JR/signature 'WeblisketSession :jm_setRole_1 "Lorg/allbinary/business/user/role/UserRole;" 'jm_setRole_1)

    
(defn jm_setAttempts_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "ATTEMPTS") @l_value)))
(JR/signature 'WeblisketSession :jm_setAttempts_1 "Ljava/lang/Integer;" 'jm_setAttempts_1)

    
(defn jm_setTimeout_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "TIMEOUT") @l_value)))
(JR/signature 'WeblisketSession :jm_setTimeout_1 "Ljava/lang/String;" 'jm_setTimeout_1)

    
(defn jm_setStoreName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) @l_value)))
(JR/signature 'WeblisketSession :jm_setStoreName_1 "Ljava/lang/String;" 'jm_setStoreName_1)

    
(defn jm_getWebAppPath_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'GLOBALS2 "WEBAPPPATH"))))

    
(defn jm_getUserName_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'UserData "USERNAME"))))

    
(defn jm_getPassword_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'UserData "PASSWORD"))))

    
(defn jm_getPaymentMethod_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/to-string-of (JR/sget 'PaymentGatewayData "NAME")))))

    
(defn jm_getAuthentication_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "AUTHENTICATED"))))

    
(defn jm_getAttempts_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "ATTEMPTS"))))

    
(defn jm_getTimeout_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/sget 'WeblisketSessionData "TIMEOUT"))))

    
(defn jm_getStoreName_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME))))

    
(defn jm_getRole_0 [this]
  (let [ l_userRole (volatile! nil)]
        (vreset! l_userRole (JR/invoke (JR/fget this :session) :jm_getAttribute_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))))
        (if (some? @l_userRole)
            (do
            (JR/scall 'UserRoleB :jm_getRole_1 (JR/invoke (JR/invoke @l_userRole :jm_getBasicUserRole_0) :jm_getRole_0)))
            (do
            nil))))

    
(defn jm_getOrder_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_basketName (volatile! nil) l_orderInterface (volatile! nil)]
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke this :jm_getStoreName_0)))
        (vreset! l_basketName (JR/invoke @l_storeFrontInterface :jm_getBasketName_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_basketName))
            (do
            (vreset! l_orderInterface (JR/invoke (JR/fget this :session) :jm_getAttribute_1 @l_basketName))
            (if (nil? @l_orderInterface)
                (do
                (vreset! l_orderInterface (Order/jnew_1 (Basket/jnew_0)))))
            (JR/invoke (JR/fget this :session) :jm_setAttribute_2 @l_basketName @l_orderInterface)
            @l_orderInterface)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Basket Name Not Found"))))))

    
(defn jm_setAuthenticated_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/invoke (JR/fget this :session) :jm_setAttribute_2 (JR/sget 'WeblisketSessionData "AUTHENTICATED") (JR/fget (JR/scall 'BooleanFactory :jm_getInstance_0) :FALSE_STRING))))
(JR/signature 'WeblisketSession :jm_setAuthenticated_1 "Z" 'jm_setAuthenticated_1)

    
(defn jm_clear_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "AUTHENTICATED"))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'WeblisketSessionData "TIMEOUT"))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME")))
        (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 (JR/sget 'UserData "USERNAME"))))

    
(defn jm_getCreationTime_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getCreationTime_0)))

    
(defn jm_getLastAccessedTime_0 [this]
  (let []
        (JR/invoke (JR/fget this :session) :jm_getLastAccessedTime_0)))

    
(defn jm_removeBasket_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_basketName (volatile! nil)]
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke this :jm_getStoreName_0)))
        (vreset! l_basketName (JR/invoke @l_storeFrontInterface :jm_getBasketName_0))
        (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_basketName))
            (do
            (JR/invoke (JR/fget this :session) :jm_removeAttribute_1 @l_basketName)))))



