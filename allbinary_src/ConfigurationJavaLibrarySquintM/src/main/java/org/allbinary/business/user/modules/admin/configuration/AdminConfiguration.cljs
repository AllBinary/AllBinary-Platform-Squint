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
;; package org.allbinary.business.user.modules.admin.configuration

(ns AdminConfiguration (:require-macros [JR]))

(JR/register 'AdminConfiguration nil '[AdminConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :contextConfigurationInterface nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/fset this :contextConfigurationInterface (JR/invoke (JR/scall 'ContextConfigurationInterfaceFactory :jm_getInstance_0) :jm_getInstance_1 (JR/sget 'AdminConfigurationData "CONTEXTNAME"))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AdminConfiguration)] (jinit_0 o) o))

    
(defn jinit_1_oLjavax_servlet_http_HttpServletRequest_ [this p_request]
  (let [ l_request p_request]
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (AdminConfiguration/jm_getFormData_1 this (JR/invoke (RequestParams/jnew_1 l_request) :jm_toHashMap_0)))
  this)

(declare jinit_1_oLjavax_servlet_http_HttpServletRequest_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljavax/servlet/http/HttpServletRequest;" jinit_1_oLjavax_servlet_http_HttpServletRequest_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_request ]
  (let [o (JR/alloc 'AdminConfiguration)] (jinit_1 o p_request) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_storeHashMap]
  (let [ l_storeHashMap p_storeHashMap]
    nil (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (AdminConfiguration/jm_getFormData_1 this l_storeHashMap))
  this)

    
(defn jm_getFormData_1 [this p_storeHashMap]
  (let [ l_storeHashMap p_storeHashMap]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "getFormData")
        (JR/invoke this :jm_setContextConfigurationInterface_1 (ContextConfiguration/jnew_1 l_storeHashMap))))
(JR/signature 'AdminConfiguration :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_write_0 [this]
  (let [ l_contextConfigurationDomDocumentMapping (volatile! nil) l_cryptFileWriter (volatile! nil)]
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_contextConfigurationDomDocumentMapping (ContextConfigurationDomDocumentMapping/jnew_1 (JR/invoke this :jm_getContextConfigurationInterface_0)))
            (vreset! l_cryptFileWriter (CryptFileWriter/jnew_2 (JR/fget (JR/scall 'ContextConfigurationData :jm_getInstance_0) :UNCRYPTED_EXTENSION) (JR/fget (JR/scall 'ContextConfigurationData :jm_getInstance_0) :ENCRYPTED_EXTENSION)))
            (JR/invoke @l_cryptFileWriter :jm_write_2 (JR/scall 'ContextConfigurationPathUtil :jm_getAbPath_1 (JR/sget 'AdminConfigurationData "CONTEXTNAME")) (JR/invoke @l_contextConfigurationDomDocumentMapping :jm_toXmlDoc_0)))))

    
(defn jm_getContextConfigurationInterface_0 [this]
  (let []
        (JR/fget this :contextConfigurationInterface)))

    
(defn jm_setContextConfigurationInterface_1 [this p_contextConfigurationInterface]
  (let [ l_contextConfigurationInterface p_contextConfigurationInterface]
        (JR/fset this :contextConfigurationInterface l_contextConfigurationInterface)))
(JR/signature 'AdminConfiguration :jm_setContextConfigurationInterface_1 "Lorg/allbinary/business/context/configuration/ContextConfigurationInterface;" 'jm_setContextConfigurationInterface_1)



