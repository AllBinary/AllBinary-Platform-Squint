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
;; package org.allbinary.input.automation.configuration

;;name="inputAutomationConfiguration", 
(ns InputAutomationConfiguration (:require-macros [JR]))

(JR/register 'InputAutomationConfiguration nil '[])

(def jsv_FILENAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_FILENAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FILENAME)
(defn jstatic_set_FILENAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FILENAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_FILENAME "InputAutomationConfig.xml")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :installed false)
  (JR/fdefault this :inputAutomationModuleConfigurationList nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationConfiguration)] (jinit_0 o) o))

    
(defn jm_getFile_0 []
  (let [this nil]
        (JR/jvm-new java.io.File (InputAutomationConfiguration/jstatic_FILENAME))))

    
(defn jm_isInstalled_0 [this]
  (let []
        (JR/fget this :installed)))

    
(defn jm_setInstalled_1 [this p_installed]
  (let [ l_installed (volatile! p_installed)]
        (JR/fset this :installed @l_installed)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Installed: ") (JR/s @l_installed)) this "setIntalled")))
(JR/signature 'InputAutomationConfiguration :jm_setInstalled_1 "Z" 'jm_setInstalled_1)

    
(defn jm_getInputAutomationModuleConfigurationList_0 [this]
  (let []
        (JR/fget this :inputAutomationModuleConfigurationList)))

    
(defn jm_save_0 [this]
  (let [ l_document (volatile! nil) l_file (volatile! nil) l_jaxbContext (volatile! nil) l_marshaller (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_file (JR/jvm-new java.io.File (InputAutomationConfiguration/jstatic_FILENAME)))
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_copy_2 (AbPath/jnew_2 (JR/invoke @l_file :jm_getAbsolutePath_0) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) (AbPath/jnew_2 (str (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0)) (JR/s ".bak.xml")) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
        (vreset! l_jaxbContext (javax.xml.bind.JAXBContext/newInstance (JR/class-literal 'InputAutomationConfiguration)))
        (vreset! l_marshaller (JR/invoke @l_jaxbContext :jm_createMarshaller_0))
        (JR/invoke @l_marshaller :jm_setProperty_2 javax.xml.bind.Marshaller/JAXB_FORMATTED_OUTPUT true)
        (JR/invoke @l_marshaller :jm_marshal_2 this @l_document)
        (JR/scall 'DomDocumentFileHelper :jm_save_2 (JR/scall 'FileWrapperUtil :jm_wrapFile_1 @l_file) @l_document)))



