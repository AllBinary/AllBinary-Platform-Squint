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
;; package org.allbinary.logic.communication.log

(ns XmlRpcRemoteLogClient (:require-macros [JR]))

(JR/register 'XmlRpcRemoteLogClient 'XmlRpcAbeClient '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :noCrypt nil)
    (JR/fset this :noCrypt (NoCrypt/jnew_0))
  this)

    
(defn jinit_1 [this p_clientInfo]
  (let [ l_clientInfo (volatile! p_clientInfo)]
        (XmlRpcAbeClient/jinit_2 this @l_clientInfo "SSLLogServ.logUtil") (jinitfields this))
  this)

(defn jnew_1 [p_clientInfo ]
  (let [o (JR/alloc 'XmlRpcRemoteLogClient)] (jinit_1 o p_clientInfo) o))

    
(defn jm_get_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_param (volatile! nil) l_serverUrl (volatile! nil) l_index (volatile! nil) l_xmlRpcClient (volatile! nil) l_hashtable (volatile! nil) l_result (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_param (BasicArrayListD/jnew_0))
            (vreset! l_serverUrl (JR/invoke (JR/invoke this :jm_getClientInfo_0) :jm_getLicenseServer_1 (JR/invoke this :jm_getServer_0)))
            (vreset! l_index (JR/invoke @l_serverUrl :jm_lastIndexOf_1 "/"))
            (vreset! l_serverUrl (str (JR/s (JR/invoke @l_serverUrl :jm_substring_2 0 (int (JR/unchecked-add @l_index 1)))) (JR/s "logservssl.php")))
            (vreset! l_xmlRpcClient (XmlRpcClient/jnew_1 @l_serverUrl))
            (JR/invoke this :jm_setClient_1 @l_xmlRpcClient)
            (JR/invoke @l_xmlRpcClient :jm_setBasicAuthentication_2 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (vreset! l_hashtable @l_anyType)
            (JR/invoke @l_param :jm_add_1 @l_hashtable)
            (vreset! l_result (JR/invoke @l_xmlRpcClient :jm_executeWithCrypt_3 (JR/invoke this :jm_getRemoteMethod_0) @l_param (JR/fget this :noCrypt)))
            (JR/println* (str (JR/s (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :RESULT_)) (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE)))) (JR/s (JR/to-string-of @l_result))))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.IOException) (do (vreset! l_e je)
            (JR/println* "IOException Trying Other Servers")
            (if (not (JR/invoke (JR/invoke @l_e :jm_getMessage_0) :jm_startsWith_1 (JR/fget this :HOST_NOT_RESOLVED)))
                (do
                (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (JR/fget this :HOST_NOT_RESOLVED_MSG))))))
                (JR/instance-of je 'XmlRpcException) (do (vreset! l_e je)
            (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType)))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn (JR/invoke this :jm_tryAnother_1 @l_anyType))) :else (throw jt))))))))
(JR/signature 'XmlRpcRemoteLogClient :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)



