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
;; package org.allbinary.logic.system.security.licensing.registration

(ns XmlRpcRemoteLicenseRegistrationClient (:require-macros [JR]))

(JR/register 'XmlRpcRemoteLicenseRegistrationClient 'XmlRpcAbeClient '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :PAGE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :PAGE "licenseregistrationserverssl.php")
  this)

    
(defn jinit_1 [this p_clientInfo]
  (let [ l_clientInfo (volatile! p_clientInfo)]
        (XmlRpcAbeClient/jinit_2 this @l_clientInfo "LicenseRegistrationServer.process") (jinitfields this)
        (JR/invoke this :jm_setServer_1 0))
  this)

(defn jnew_1 [p_clientInfo ]
  (let [o (JR/alloc 'XmlRpcRemoteLicenseRegistrationClient)] (jinit_1 o p_clientInfo) o))

    
(defn jm_get_2 [this p_anyType p_cryptInterface]
  (let [ l_anyType (volatile! p_anyType) l_cryptInterface (volatile! p_cryptInterface) l_server (volatile! nil) l_stringBuffer (volatile! nil) l_param (volatile! nil) l_serverUrl (volatile! nil) l_index (volatile! nil) l_xmlRpcClient (volatile! nil) l_hashtable (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_server (JR/invoke (JR/invoke this :jm_getClientInfo_0) :jm_getLicenseServer_1 (JR/invoke this :jm_getServer_0)))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :TRYING))
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getServer_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SEP))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_server)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START_LABEL)) (JR/s (JR/to-string-of @l_stringBuffer))) this (JR/fget (JR/fget this :commonStrings) :GET))
            (vreset! l_param (BasicArrayListD/jnew_0))
            (vreset! l_serverUrl (JR/invoke (JR/invoke this :jm_getClientInfo_0) :jm_getLicenseServer_1 (JR/invoke this :jm_getServer_0)))
            (vreset! l_index (JR/invoke @l_serverUrl :jm_lastIndexOf_1 "/"))
            (vreset! l_serverUrl (str (JR/s (JR/invoke @l_serverUrl :jm_substring_2 0 (int (JR/unchecked-add @l_index 1)))) (JR/s (JR/fget this :PAGE))))
            (vreset! l_xmlRpcClient (XmlRpcClient/jnew_1 @l_serverUrl))
            (JR/invoke this :jm_setClient_1 @l_xmlRpcClient)
            (JR/invoke @l_xmlRpcClient :jm_setBasicAuthentication_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (vreset! l_hashtable @l_anyType)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :CLIENT_INFO)) (JR/s (JR/to-string-of @l_hashtable))) this (JR/fget (JR/fget this :commonStrings) :GET))
            (JR/invoke @l_param :jm_add_1 @l_hashtable)
            (vreset! l_result (JR/invoke @l_xmlRpcClient :jm_executeWithCrypt_3 (JR/invoke this :jm_getRemoteMethod_0) @l_param @l_cryptInterface))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :RESULT)) (JR/s (JR/to-string-of @l_result))) this (JR/fget (JR/fget this :commonStrings) :GET))
            (JR/sset 'XmlRpcRemoteLicenseRegistrationClient "isOnline" true)
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.IOException) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget this :TRYING_OTHER_SERVERS)) (JR/s (JR/invoke (JR/scall 'ExceptionUtil :jm_getInstance_0) :jm_getStackTrace_1 @l_e))) this (JR/fget (JR/fget this :commonStrings) :GET))
            (if (not (JR/invoke (JR/invoke @l_e :jm_getMessage_0) :jm_startsWith_1 (JR/fget this :HOST_NOT_RESOLVED)))
                (do
                (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget this :HOST_NOT_RESOLVED_MSG))))))
                (JR/instance-of je 'XmlRpcException) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget this :SERVER_REPORTED_ERROR) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
            (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType)))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget this :UNKNOWN_ERROR) this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
            (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType))) :else (throw jt))))))))
(JR/signature 'XmlRpcRemoteLicenseRegistrationClient :jm_get_2 "Ljava/lang/Object;Lorg/allbinary/init/crypt/jcehelper/CryptInterface;" 'jm_get_2)



