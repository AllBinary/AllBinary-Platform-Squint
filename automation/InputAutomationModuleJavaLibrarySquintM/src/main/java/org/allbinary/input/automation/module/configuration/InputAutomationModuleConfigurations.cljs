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
;; package org.allbinary.input.automation.module.configuration

(ns InputAutomationModuleConfigurations (:require-macros [JR]))

(JR/register 'InputAutomationModuleConfigurations nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :hashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_io_File_ [this p_abeClientInformation p_file]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_file (volatile! p_file) l_bytes (volatile! nil) l_idFile (volatile! nil) l_length (volatile! nil) l_data (volatile! nil) l_endIndex (volatile! nil) l_document (volatile! nil) l_nodeList (volatile! nil) l_nameNodeList (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setHashMap_1 (JR/jvm-new java.util.HashMap))
        (vreset! l_bytes (JR/anew "BYTE" 1 100000))
        (vreset! l_idFile (JR/jvm-new java.io.FileInputStream @l_file))
        (vreset! l_length (JR/invoke @l_idFile :jm_read_1 @l_bytes))
        (vreset! l_data (JR/new-string @l_bytes))
        (vreset! l_endIndex (JR/invoke @l_data :jm_lastIndexOf_1 \>))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_data :jm_substring_2 0 (int (JR/unchecked-add @l_endIndex 1)))))
        (vreset! l_nodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'NewInputAutomationModulesData "NAME")))
        (if (> (JR/invoke @l_nodeList :jm_getLength_0) 0)
            (do
            (vreset! l_nameNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'InputAutomationModuleData "NAME")))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Module(s) Specified: ") (JR/s (JR/invoke @l_nameNodeList :jm_getLength_0))) this "Contructor")
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nameNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_node (JR/invoke @l_nameNodeList :jm_item_1 @l_index))
                (JR/invoke this :jm_add_1 (InputAutomationModuleConfiguration/jnew_2 @l_abeClientInformation @l_node)))))))
  this)

(declare jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_io_File_ jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_w3c_dom_Document_)
(defn jinit_2 [& jargs]
  (JR/overload "jinit_2" [["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/io/File;" jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Ljava_io_File_]["Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/w3c/dom/Document;" jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_w3c_dom_Document_]] (rest jargs) jargs))

(defn jnew_2 [p_abeClientInformation p_file ]
  (let [o (JR/alloc 'InputAutomationModuleConfigurations)] (jinit_2 o p_abeClientInformation p_file) o))

    
(defn jinit_2_oLorg_allbinary_logic_system_security_licensing_AbeClientInformationInterface_Lorg_w3c_dom_Document_ [this p_abeClientInformation p_document]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_document (volatile! p_document) l_nameNodeList (volatile! nil) l_node (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setHashMap_1 (JR/jvm-new java.util.HashMap))
        (vreset! l_nameNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'InputAutomationModuleData "NAME")))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Module(s) Specified: ") (JR/s (JR/invoke @l_nameNodeList :jm_getLength_0))) this "Contructor")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nameNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nameNodeList :jm_item_1 @l_index))
            (JR/invoke this :jm_add_1 (InputAutomationModuleConfiguration/jnew_2 @l_abeClientInformation @l_node)))))
  this)

    
(defn jinit_1 [this p_inputAutomationModuleConfigurationList]
  (let [ l_inputAutomationModuleConfigurationList (volatile! p_inputAutomationModuleConfigurationList) l_size (volatile! nil) l_inputAutomationModuleConfiguration (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setHashMap_1 (JR/jvm-new java.util.HashMap))
        (vreset! l_size (JR/invoke @l_inputAutomationModuleConfigurationList :jm_size_0))
        (vreset! l_inputAutomationModuleConfiguration nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_inputAutomationModuleConfiguration (JR/invoke @l_inputAutomationModuleConfigurationList :jm_get_1 @l_index))
            (JR/invoke this :jm_add_1 @l_inputAutomationModuleConfiguration))))
  this)

(defn jnew_1 [p_inputAutomationModuleConfigurationList ]
  (let [o (JR/alloc 'InputAutomationModuleConfigurations)] (jinit_1 o p_inputAutomationModuleConfigurationList) o))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_setHashMap_1 (JR/jvm-new java.util.HashMap)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationModuleConfigurations)] (jinit_0 o) o))

    
(defn jm_add_1 [this p_inputAutomationModuleConfiguration]
  (let [ l_inputAutomationModuleConfiguration (volatile! p_inputAutomationModuleConfiguration)]
        (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_put_2 (JR/invoke @l_inputAutomationModuleConfiguration :jm_getClassName_0) @l_inputAutomationModuleConfiguration)))
(JR/signature 'InputAutomationModuleConfigurations :jm_add_1 "Lorg/allbinary/input/automation/module/configuration/InputAutomationModuleConfiguration;" 'jm_add_1)

    
(defn jm_remove_1 [this p_inputAutomationModuleConfiguration]
  (let [ l_inputAutomationModuleConfiguration (volatile! p_inputAutomationModuleConfiguration)]
        (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_remove_1 (JR/invoke @l_inputAutomationModuleConfiguration :jm_getClassName_0))))
(JR/signature 'InputAutomationModuleConfigurations :jm_remove_1 "Lorg/allbinary/input/automation/module/configuration/InputAutomationModuleConfiguration;" 'jm_remove_1)

    
(defn jm_getHashMap_0 [this]
  (let []
        (JR/fget this :hashMap)))

    
(defn jm_setHashMap_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/fset this :hashMap @l_hashMap)))
(JR/signature 'InputAutomationModuleConfigurations :jm_setHashMap_1 "Ljava/util/HashMap;" 'jm_setHashMap_1)



