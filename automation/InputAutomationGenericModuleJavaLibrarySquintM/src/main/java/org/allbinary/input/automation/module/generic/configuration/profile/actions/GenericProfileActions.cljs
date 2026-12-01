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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions

(ns GenericProfileActions (:require-macros [JR]))

(JR/register 'GenericProfileActions nil '[DomNodeInterface DomDocumentMappingInterface])

(def jsv_DEFAULT_PROFILE_ACTIONS_PATH (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DEFAULT_PROFILE_ACTIONS_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT_PROFILE_ACTIONS_PATH)
(defn jstatic_set_DEFAULT_PROFILE_ACTIONS_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT_PROFILE_ACTIONS_PATH v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DEFAULT_PROFILE_ACTIONS_PATH (str (JR/s (JR/sget 'GenericProfiles "DEFAULT_PROFILES_PATH")) (JR/s "actions/")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonFileStrings nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :genericProfileActionsJPanel nil)
  (JR/fdefault this :actionsDefaultListModelHelper nil)
  (JR/fdefault this :hashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonFileStrings (JR/scall 'CommonDataFileStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_genericProfileActionsJPanel p_name]
  (let [ l_genericProfileActionsJPanel (volatile! p_genericProfileActionsJPanel) l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_init_1 @l_genericProfileActionsJPanel)
        (JR/invoke this :jm_load_0))
  this)

(defn jnew_2 [p_genericProfileActionsJPanel p_name ]
  (let [o (JR/alloc 'GenericProfileActions)] (jinit_2 o p_genericProfileActionsJPanel p_name) o))

    
(defn jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_ [this p_genericProfileActionsJPanel p_abPath p_name]
  (let [ l_genericProfileActionsJPanel (volatile! p_genericProfileActionsJPanel) l_abPath (volatile! p_abPath) l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_init_1 @l_genericProfileActionsJPanel)
        (JR/invoke this :jm_load_0))
  this)

(declare jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_ jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Ljava_io_FileInputStream_Ljava_lang_String_)
(defn jinit_3 [& jargs]
  (JR/overload "jinit_3" [["Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActionsJPanel;Lorg/allbinary/logic/io/path/AbPath;Ljava/lang/String;" jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Lorg_allbinary_logic_io_path_AbPath_Ljava_lang_String_]["Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActionsJPanel;Ljava/io/FileInputStream;Ljava/lang/String;" jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Ljava_io_FileInputStream_Ljava_lang_String_]] (rest jargs) jargs))

(defn jnew_3 [p_genericProfileActionsJPanel p_abPath p_name ]
  (let [o (JR/alloc 'GenericProfileActions)] (jinit_3 o p_genericProfileActionsJPanel p_abPath p_name) o))

    
(defn jinit_3_oLorg_allbinary_input_automation_module_generic_configuration_profile_actions_GenericProfileActionsJPanel_Ljava_io_FileInputStream_Ljava_lang_String_ [this p_genericProfileActionsJPanel p_fileInputStream p_name]
  (let [ l_genericProfileActionsJPanel (volatile! p_genericProfileActionsJPanel) l_fileInputStream (volatile! p_fileInputStream) l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_init_1 @l_genericProfileActionsJPanel)
        (JR/invoke this :jm_fileInit_1 @l_fileInputStream))
  this)

    
(defn jm_init_1 [this p_genericProfileActionsJPanel]
  (let [ l_genericProfileActionsJPanel (volatile! p_genericProfileActionsJPanel)]
        (JR/invoke this :jm_setGenericProfileActionsJPanel_1 @l_genericProfileActionsJPanel)
        (JR/fset this :actionsDefaultListModelHelper (DefaultListModelHelper/jnew_0))
        (JR/invoke this :jm_setHashMap_1 (JR/jvm-new java.util.HashMap))))
(JR/signature 'GenericProfileActions :jm_init_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActionsJPanel;" 'jm_init_1)

    
(defn jm_save_0 [this]
  (let [ l_idFile (volatile! nil) l_idOutData (volatile! nil)]
        (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (str (JR/s (str (JR/s (GenericProfileActions/jstatic_DEFAULT_PROFILE_ACTIONS_PATH)) (JR/s (JR/invoke this :jm_getName_0)))) (JR/s (JR/fget (JR/fget this :commonFileStrings) :_XML)))))
        (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
        (JR/invoke @l_idOutData :jm_writeBytes_1 (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke this :jm_toXmlDoc_0)))))

    
(defn jm_getFile_1 [this p_name]
  (let [ l_name (volatile! p_name) l_fileName (volatile! nil)]
        (vreset! l_fileName (str (JR/s (str (JR/s (GenericProfileActions/jstatic_DEFAULT_PROFILE_ACTIONS_PATH)) (JR/s @l_name))) (JR/s (JR/fget (JR/fget this :commonFileStrings) :_XML))))
        (JR/jvm-new java.io.File @l_fileName)))
(JR/signature 'GenericProfileActions :jm_getFile_1 "Ljava/lang/String;" 'jm_getFile_1)

    
(defn jm_load_0 [this]
  (let [ l_file (volatile! nil) l_idFile (volatile! nil)]
        (vreset! l_file (JR/invoke this :jm_getFile_1 (JR/invoke this :jm_getName_0)))
        (if (JR/invoke @l_file :jm_isFile_0)
            (do
            (vreset! l_idFile (JR/jvm-new java.io.FileInputStream @l_file))
            (JR/invoke this :jm_fileInit_1 @l_idFile))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No Profile: ") (JR/s (JR/invoke @l_file :jm_getAbsolutePath_0))) this "Contructor")))))

    
(defn jm_fileInit_1 [this p_fileInputStream]
  (let [ l_fileInputStream (volatile! p_fileInputStream) l_bytes (volatile! nil) l_length (volatile! nil) l_data (volatile! nil) l_endIndex (volatile! nil) l_document (volatile! nil) l_nameNodeList (volatile! nil) l_node (volatile! nil) l_nodeList (volatile! nil) l_index (volatile! nil)]
        (vreset! l_bytes (JR/anew "BYTE" 1 100000))
        (vreset! l_length (JR/invoke @l_fileInputStream :jm_read_1 @l_bytes))
        (vreset! l_data (JR/new-string @l_bytes))
        (vreset! l_endIndex (JR/invoke @l_data :jm_lastIndexOf_1 \>))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_data :jm_substring_2 0 (int (JR/unchecked-add @l_endIndex 1)))))
        (vreset! l_nameNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'GenericProfileActionsData "NAME")))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Profiles Specified: ") (JR/s (JR/invoke @l_nameNodeList :jm_getLength_0))) this "Contructor")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nameNodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_node (JR/invoke @l_nameNodeList :jm_item_1 @l_index))
            (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
            (if (some? @l_nodeList)
                (do
                (JR/invoke this :jm_initActions_1 @l_nodeList))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (JR/sget 'GenericProfileActionData "NAME")) (JR/s " Name Node Node Children"))))))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Loaded: ") (JR/s (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_size_0)))) (JR/s " Configuration Profile Action(s)")) this "Contructor")
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0)))
(JR/signature 'GenericProfileActions :jm_fileInit_1 "Ljava/io/FileInputStream;" 'jm_fileInit_1)

    
(defn jm_initActions_1 [this p_nodeList]
  (let [ l_nodeList (volatile! p_nodeList) l_actionNode (volatile! nil) l_genericConfigurationProfileAction (volatile! nil) l_index (volatile! nil)]
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_actionNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (some? @l_actionNode)
                (do
                (vreset! l_genericConfigurationProfileAction (GenericProfileAction/jnew_2 (JR/invoke (JR/invoke this :jm_getGenericProfileActionsJPanel_0) :jm_getGenericProfileActionJPanel_0) @l_actionNode))
                (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_put_2 (JR/invoke @l_genericConfigurationProfileAction :jm_getName_0) @l_genericConfigurationProfileAction)
                (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_add_1 (JR/invoke @l_genericConfigurationProfileAction :jm_getName_0)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (JR/sget 'GenericProfileActionData "NAME")) (JR/s " Node Null"))))))))))
(JR/signature 'GenericProfileActions :jm_initActions_1 "Lorg/w3c/dom/NodeList;" 'jm_initActions_1)

    
(defn jm_getDefaultListModelHelper_0 [this]
  (let []
        (JR/fget this :actionsDefaultListModelHelper)))

    
(defn jm_getAction_1 [this p_string]
  (let [ l_string (volatile! p_string)]
        (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_get_1 @l_string)))
(JR/signature 'GenericProfileActions :jm_getAction_1 "Ljava/lang/String;" 'jm_getAction_1)

    
(defn jm_add_1 [this p_name]
  (let [ l_name (volatile! p_name) l_genericProfileAction (volatile! nil)]
        (vreset! l_genericProfileAction (GenericProfileAction/jnew_1 @l_name))
        (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_put_2 (JR/invoke @l_genericProfileAction :jm_getName_0) @l_genericProfileAction)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_add_1 (JR/invoke @l_genericProfileAction :jm_getName_0))
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0)
        (JR/invoke this :jm_save_0)))
(JR/signature 'GenericProfileActions :jm_add_1 "Ljava/lang/String;" 'jm_add_1)

    
(defn jm_remove_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_remove_1 @l_name)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_remove_1 @l_name)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0)
        (JR/invoke this :jm_save_0)))
(JR/signature 'GenericProfileActions :jm_remove_1 "Ljava/lang/String;" 'jm_remove_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_set (volatile! nil) l_actionNameArray (volatile! nil) l_size (volatile! nil) l_nextActionName (volatile! nil) l_nextGenericProfileAction (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfileActionsData "NAME")))
        (vreset! l_set (JR/invoke (JR/invoke this :jm_getHashMap_0) :jm_keySet_0))
        (vreset! l_actionNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_actionNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextActionName (JR/aget* @l_actionNameArray @l_index))
            (vreset! l_nextGenericProfileAction (JR/invoke this :jm_getAction_1 @l_nextActionName))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_nextGenericProfileAction :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'GenericProfileActions :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_document (volatile! nil) l_node (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_node (JR/invoke this :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_document :jm_appendChild_1 @l_node)
        @l_document))

    
(defn jm_getGenericProfileActionsJPanel_0 [this]
  (let []
        (JR/fget this :genericProfileActionsJPanel)))

    
(defn jm_setGenericProfileActionsJPanel_1 [this p_genericProfileActionsJPanel]
  (let [ l_genericProfileActionsJPanel (volatile! p_genericProfileActionsJPanel)]
        (JR/fset this :genericProfileActionsJPanel @l_genericProfileActionsJPanel)))
(JR/signature 'GenericProfileActions :jm_setGenericProfileActionsJPanel_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActionsJPanel;" 'jm_setGenericProfileActionsJPanel_1)

    
(defn jm_getHashMap_0 [this]
  (let []
        (JR/fget this :hashMap)))

    
(defn jm_setHashMap_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/fset this :hashMap @l_hashMap)))
(JR/signature 'GenericProfileActions :jm_setHashMap_1 "Ljava/util/HashMap;" 'jm_setHashMap_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'GenericProfileActions :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)



