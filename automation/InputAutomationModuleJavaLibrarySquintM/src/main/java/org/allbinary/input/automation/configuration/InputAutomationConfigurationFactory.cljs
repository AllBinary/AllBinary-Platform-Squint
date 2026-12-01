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

(ns InputAutomationConfigurationFactory (:require-macros [JR]))

(JR/register 'InputAutomationConfigurationFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InputAutomationConfigurationFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :inputAutomationConfiguration nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :inputAutomationConfiguration nil)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InputAutomationConfigurationFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationConfigurationFactory)] (jinit_0 o) o))

    
(defn jm_init_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_INPUT_AUTOMATION_CONFIGURATION (volatile! nil) l_file (volatile! nil) l_jaxbContext (volatile! nil) l_unmarshaller (volatile! nil) l_root (volatile! nil) l_inputAutomationModuleConfigurationList (volatile! nil) l_size (volatile! nil) l_inputAutomationModuleConfiguration (volatile! nil) l_index (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_INPUT_AUTOMATION_CONFIGURATION "InputAutomationConfiguration")
        (vreset! l_file (JR/scall 'InputAutomationConfiguration :jm_getFile_0))
        (if (JR/invoke @l_file :jm_isFile_0)
            (do
            (JR/invoke @l_logUtil :jm_putF_3 "LoadingConfiguration" @l_INPUT_AUTOMATION_CONFIGURATION (JR/fget @l_commonStrings :INIT))
            (vreset! l_jaxbContext (javax.xml.bind.JAXBContext/newInstance (JR/class-literal 'InputAutomationConfiguration)))
            (vreset! l_unmarshaller (JR/invoke @l_jaxbContext :jm_createUnmarshaller_0))
            (vreset! l_root (JR/invoke @l_unmarshaller :jm_unmarshal_2 (JR/jvm-new javax.xml.transform.stream.StreamSource (JR/jvm-new java.io.FileInputStream @l_file)) (JR/class-literal 'InputAutomationConfiguration)))
            (JR/fset this :inputAutomationConfiguration (JR/invoke @l_root :jm_getValue_0))
            (vreset! l_inputAutomationModuleConfigurationList (JR/invoke (JR/fget this :inputAutomationConfiguration) :jm_getInputAutomationModuleConfigurationList_0))
            (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "isInstalled: ") (JR/s (JR/invoke (JR/fget this :inputAutomationConfiguration) :jm_isInstalled_0)))) (JR/s " inputAutomationModuleConfigurationList: "))) (JR/s @l_inputAutomationModuleConfigurationList)) @l_INPUT_AUTOMATION_CONFIGURATION (JR/fget @l_commonStrings :INIT))
            (if (some? @l_inputAutomationModuleConfigurationList)
                (do
                (vreset! l_size (JR/invoke @l_inputAutomationModuleConfigurationList :jm_size_0))
                (vreset! l_inputAutomationModuleConfiguration nil)
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputAutomationModuleConfiguration (JR/invoke @l_inputAutomationModuleConfigurationList :jm_get_1 @l_index))
                    (JR/invoke @l_inputAutomationModuleConfiguration :jm_init_1 @l_abeClientInformation)))))
            (JR/invoke @l_logUtil :jm_putF_3 "LoadedConfiguration" @l_INPUT_AUTOMATION_CONFIGURATION (JR/fget @l_commonStrings :INIT)))
            (do
            (JR/invoke @l_logUtil :jm_putF_3 "New Configuration" @l_INPUT_AUTOMATION_CONFIGURATION (JR/fget @l_commonStrings :INIT))
            (JR/fset this :inputAutomationConfiguration (InputAutomationConfiguration/jnew_0))))))
(JR/signature 'InputAutomationConfigurationFactory :jm_init_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_init_1)



