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
;; package org.allbinary.logic.communication.xmlrpc

(ns XmlRpcAbeClient (:require-macros [JR]))

(JR/register 'XmlRpcAbeClient nil '[])

(def jsv_isOnline (atom false))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_isOnline [] (JR/ensure-init jclinit-state jclinit) @jsv_isOnline)
(defn jstatic_set_isOnline [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_isOnline v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_isOnline true)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :remoteMethod nil)
  (JR/fdefault this :clientInfo nil)
  (JR/fdefault this :client nil)
  (JR/fdefault this :server 0)
  (JR/fdefault this :start 0)
  (JR/fdefault this :maxServers 0)
  (JR/fdefault this :isDone false)
  (JR/fdefault this :START_SERVER nil)
  (JR/fdefault this :TRYING nil)
  (JR/fdefault this :SEP nil)
  (JR/fdefault this :CLIENT_INFO nil)
  (JR/fdefault this :RESULT nil)
  (JR/fdefault this :INVALID nil)
  (JR/fdefault this :EXCEPTION_IN_CLIENT nil)
  (JR/fdefault this :SERVER_REPORTED_ERROR nil)
  (JR/fdefault this :UNKNOWN_ERROR nil)
  (JR/fdefault this :TRYING_OTHER_SERVERS nil)
  (JR/fdefault this :HOST_NOT_RESOLVED_MSG nil)
  (JR/fdefault this :HOST_NOT_RESOLVED nil)
  (JR/fdefault this :myRandomFactory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :client (JR/sget 'NullXmlRpcHandler "NULL_XML_RPC_HANDLER"))
    (JR/fset this :START_SERVER "Start With Server #")
    (JR/fset this :TRYING "Trying Server #")
    (JR/fset this :SEP (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :COLON_SEP))
    (JR/fset this :CLIENT_INFO "Client Info: \n")
    (JR/fset this :RESULT (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :RESULT_)) (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
    (JR/fset this :INVALID "License data is Invalid Trying Other Servers")
    (JR/fset this :EXCEPTION_IN_CLIENT "Exception in client")
    (JR/fset this :SERVER_REPORTED_ERROR "Server reported error")
    (JR/fset this :UNKNOWN_ERROR "Unknown License Retrieval Failure")
    (JR/fset this :TRYING_OTHER_SERVERS "IOException Trying Other Servers")
    (JR/fset this :HOST_NOT_RESOLVED_MSG "Not Trying Again Since Host Unresolved")
    (JR/fset this :HOST_NOT_RESOLVED "Host is unresolved")
    (JR/fset this :myRandomFactory (JR/scall 'MyRandomFactory :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_clientInfo p_remoteMethod]
  (let [ l_clientInfo (volatile! p_clientInfo) l_remoteMethod (volatile! p_remoteMethod) l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :remoteMethod @l_remoteMethod)
        (JR/fset this :clientInfo @l_clientInfo)
        (if (> (JR/invoke @l_clientInfo :jm_getNumberOfLicenseServers_0) 1)
            (do
            (JR/fset this :maxServers (int (JR/unchecked-subtract (JR/invoke @l_clientInfo :jm_getNumberOfLicenseServers_0) 2)))
            (JR/fset this :start (int (JR/unchecked-add (JR/invoke (JR/fget this :myRandomFactory) :jm_getAbsoluteNextInt_1 (JR/fget this :maxServers)) 1))))
            (if (== (JR/invoke @l_clientInfo :jm_getNumberOfLicenseServers_0) 1)
            (do
            (JR/fset this :maxServers 0)
            (JR/fset this :start 0))))
        (JR/fset this :isDone false)
        (JR/fset this :server (JR/fget this :start))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :START_SERVER))
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getServer_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :SEP))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_clientInfo :jm_getLicenseServer_1 (JR/invoke this :jm_getServer_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_2 [p_clientInfo p_remoteMethod ]
  (let [o (JR/alloc 'XmlRpcAbeClient)] (jinit_2 o p_clientInfo p_remoteMethod) o))

    
(defn jm_get_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/scall 'ForcedLogUtil :jm_log_2 (JR/fget (JR/fget this :commonStrings) :NOT_IMPLEMENTED) this)
        (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT)))
(JR/signature 'XmlRpcAbeClient :jm_get_1 "Ljava/lang/Object;" 'jm_get_1)

    
(defn jm_tryAnother_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)](JR/method
        (if (< (JR/invoke this :jm_getServer_0) (JR/invoke this :jm_getMaxServers_0))
            (do
            (JR/invoke this :jm_setServer_1 (int (JR/unchecked-add (JR/invoke this :jm_getServer_0) 1))))
            (do
            (JR/invoke this :jm_setServer_1 0)))
        (if (and (not (== (JR/invoke this :jm_getServer_0) (JR/invoke this :jm_getStart_0))) (not (JR/invoke this :jm_isIsDone_0)))
            (do
            (JR/jreturn (JR/invoke this :jm_get_1 @l_anyType)))
            (do
            (JR/invoke this :jm_setIsDone_1 true)))
        (JR/jthrow (JR/jvm-new java.lang.Exception "Tried All Servers But Still Failed")))))
(JR/signature 'XmlRpcAbeClient :jm_tryAnother_1 "Ljava/lang/Object;" 'jm_tryAnother_1)

    
(defn jm_getClientInfo_0 [this]
  (let []
        (JR/fget this :clientInfo)))

    
(defn jm_getClient_0 [this]
  (let []
        (JR/fget this :client)))

    
(defn jm_setClient_1 [this p_client]
  (let [ l_client (volatile! p_client)]
        (JR/fset this :client @l_client)))
(JR/signature 'XmlRpcAbeClient :jm_setClient_1 "Lorg/apache/xmlrpc/XmlRpcClient;" 'jm_setClient_1)

    
(defn jm_getServer_0 [this]
  (let []
        (JR/fget this :server)))

    
(defn jm_setServer_1 [this p_server]
  (let [ l_server (volatile! p_server)]
        (JR/fset this :server @l_server)))
(JR/signature 'XmlRpcAbeClient :jm_setServer_1 "I" 'jm_setServer_1)

    
(defn jm_getStart_0 [this]
  (let []
        (JR/fget this :start)))

    
(defn jm_setStart_1 [this p_start]
  (let [ l_start (volatile! p_start)]
        (JR/fset this :start @l_start)))
(JR/signature 'XmlRpcAbeClient :jm_setStart_1 "I" 'jm_setStart_1)

    
(defn jm_getMaxServers_0 [this]
  (let []
        (JR/fget this :maxServers)))

    
(defn jm_setMaxServers_1 [this p_maxServers]
  (let [ l_maxServers (volatile! p_maxServers)]
        (JR/fset this :maxServers @l_maxServers)))
(JR/signature 'XmlRpcAbeClient :jm_setMaxServers_1 "I" 'jm_setMaxServers_1)

    
(defn jm_isIsDone_0 [this]
  (let []
        (JR/fget this :isDone)))

    
(defn jm_setIsDone_1 [this p_isDone]
  (let [ l_isDone (volatile! p_isDone)]
        (JR/fset this :isDone @l_isDone)))
(JR/signature 'XmlRpcAbeClient :jm_setIsDone_1 "Z" 'jm_setIsDone_1)

    
(defn jm_getRemoteMethod_0 [this]
  (let []
        (JR/fget this :remoteMethod)))



