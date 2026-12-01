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
;; package org.allbinary.business.context.configuration

(ns ContextConfigurationInterfaceFactory (:require-macros [JR]))

(JR/register 'ContextConfigurationInterfaceFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ContextConfigurationInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ContextConfigurationInterfaceFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ContextConfigurationInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1_oLorg_w3c_dom_Document_ [this p_document]
  (let [ l_document (volatile! p_document) l_contextConfigurationData (volatile! nil) l_contextConfigurationNode (volatile! nil)]
        (vreset! l_contextConfigurationData (JR/scall 'ContextConfigurationData :jm_getInstance_0))
        (vreset! l_contextConfigurationNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_contextConfigurationData :NAME) (JR/invoke @l_document :jm_getChildNodes_0)))
        (JR/invoke (ContextConfigurationView/jnew_1 @l_contextConfigurationNode) :jm_getContextConfigurationInterface_0)))
(JR/signature 'ContextConfigurationInterfaceFactory :jm_getInstance_1 "Lorg/w3c/dom/Document;" 'jm_getInstance_1_oLorg_w3c_dom_Document_)

(declare jm_getInstance_1_oLorg_w3c_dom_Document_ jm_getInstance_1_oLjava_lang_String_)
(defn jm_getInstance_1 [& jargs]
  (JR/overload "jm_getInstance_1" [["Lorg/w3c/dom/Document;" jm_getInstance_1_oLorg_w3c_dom_Document_]["Ljava/lang/String;" jm_getInstance_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_getInstance_1_oLjava_lang_String_ [this p_contextName]
  (let [ l_contextName (volatile! p_contextName) l_abPath (volatile! nil) l_contextConfigurationData (volatile! nil) l_documentString (volatile! nil) l_document (volatile! nil)]
        (vreset! l_abPath (JR/scall 'ContextConfigurationPathUtil :jm_getAbPath_1 @l_contextName))
        (vreset! l_contextConfigurationData (JR/scall 'ContextConfigurationData :jm_getInstance_0))
        (vreset! l_documentString (JR/invoke (CryptFileReader/jnew_2 (JR/fget @l_contextConfigurationData :UNCRYPTED_EXTENSION) (JR/fget @l_contextConfigurationData :ENCRYPTED_EXTENSION)) :jm_get_1 @l_abPath))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_documentString))
        (JR/invoke this :jm_getInstance_1 @l_document)))
(JR/signature 'ContextConfigurationInterfaceFactory :jm_getInstance_1 "Ljava/lang/String;" 'jm_getInstance_1_oLjava_lang_String_)



