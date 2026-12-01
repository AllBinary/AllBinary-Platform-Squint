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
;; package org.allbinary.input.automation.module.generic.configuration.profile

(ns GenericProfiles (:require-macros [JR]))

(JR/register 'GenericProfiles nil '[DomNodeInterface DomDocumentMappingInterface])

(def jsv_DEFAULT_PROFILES_PATH (atom nil))
(def jsv_DEFAULT_PROFILE_ACTIONS_PATH (atom nil))
(def jsv_DEFAULT_FILE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DEFAULT_PROFILES_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT_PROFILES_PATH)
(defn jstatic_set_DEFAULT_PROFILES_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT_PROFILES_PATH v))
(defn jstatic_DEFAULT_PROFILE_ACTIONS_PATH [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT_PROFILE_ACTIONS_PATH)
(defn jstatic_set_DEFAULT_PROFILE_ACTIONS_PATH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT_PROFILE_ACTIONS_PATH v))
(defn jstatic_DEFAULT_FILE [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT_FILE)
(defn jstatic_set_DEFAULT_FILE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT_FILE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DEFAULT_PROFILES_PATH "./modules/configs/profiles/")
    (reset! jsv_DEFAULT_PROFILE_ACTIONS_PATH (str (JR/s (GenericProfiles/jstatic_DEFAULT_PROFILES_PATH)) (JR/s "actions/")))
    (reset! jsv_DEFAULT_FILE (str (JR/s (GenericProfiles/jstatic_DEFAULT_PROFILES_PATH)) (JR/s "profiles.xml")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :profilesDefaultListModelHelper nil)
  (JR/fdefault this :fileName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_fileName]
  (let [ l_fileName (volatile! p_fileName) l_bytes (volatile! nil) l_idFile (volatile! nil) l_length (volatile! nil) l_data (volatile! nil) l_endIndex (volatile! nil) l_document (volatile! nil) l_nodeList (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :fileName @l_fileName)
        (JR/fset this :profilesDefaultListModelHelper (DefaultListModelHelper/jnew_0))
        (JR/fset this :hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (if (JR/invoke (JR/jvm-new java.io.File @l_fileName) :jm_isFile_0)
            (do
            (vreset! l_bytes (JR/anew "BYTE" 1 100000))
            (vreset! l_idFile (JR/jvm-new java.io.FileInputStream @l_fileName))
            (vreset! l_length (JR/invoke @l_idFile :jm_read_1 @l_bytes))
            (vreset! l_data (JR/new-string @l_bytes))
            (vreset! l_endIndex (JR/invoke @l_data :jm_lastIndexOf_1 \>))
            (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (JR/invoke @l_data :jm_substring_2 0 (int (JR/unchecked-add @l_endIndex 1)))))
            (vreset! l_nodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/sget 'GenericProfilesData "NAME")))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Profiles Specified: ") (JR/s (JR/invoke @l_nodeList :jm_getLength_0))) this "Contructor")
            (if (some? @l_nodeList)
                (do
                (JR/invoke this :jm_initProfiles_1 (JR/invoke @l_nodeList :jm_item_1 0)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (JR/sget 'GenericProfileActionData "NAME")) (JR/s " Name Node Node Children"))))))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Loaded: ") (JR/s (JR/invoke (JR/fget this :hashMap) :jm_size_0)))) (JR/s " Configuration Profile Actions")) this "Contructor"))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No Generic Profile: ") (JR/s @l_fileName)) this "Contructor")))
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0))
  this)

(defn jnew_1 [p_fileName ]
  (let [o (JR/alloc 'GenericProfiles)] (jinit_1 o p_fileName) o))

    
(defn jm_initProfiles_1 [this p_node]
  (let [ l_node (volatile! p_node) l_nodeList (volatile! nil) l_profileNameNode (volatile! nil) l_genericProfile (volatile! nil) l_index (volatile! nil)]
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileNameNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_profileNameNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileData "NAME")) 0)
                (do
                (vreset! l_genericProfile (GenericProfile/jnew_1 @l_profileNameNode))
                (JR/invoke (JR/fget this :hashMap) :jm_put_2 (JR/invoke @l_genericProfile :jm_getName_0) @l_genericProfile)
                (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_add_1 (JR/invoke @l_genericProfile :jm_getName_0))))))))
(JR/signature 'GenericProfiles :jm_initProfiles_1 "Lorg/w3c/dom/Node;" 'jm_initProfiles_1)

    
(defn jm_getDefaultListModelHelper_0 [this]
  (let []
        (JR/fget this :profilesDefaultListModelHelper)))

    
(defn jm_get_1 [this p_name]
  (let [ l_name (volatile! p_name) l_genericProfile (volatile! nil) l_commonStrings (volatile! nil)]
        (vreset! l_genericProfile (JR/invoke (JR/fget this :hashMap) :jm_get_1 @l_name))
        (if (nil? @l_genericProfile)
            (do
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "No Generic Profile Named: ") (JR/s @l_name))) (JR/s " availability was: "))) (JR/s (JR/fget this :hashMap))) this (JR/fget @l_commonStrings :GET))))
        @l_genericProfile))
(JR/signature 'GenericProfiles :jm_get_1 "Ljava/lang/String;" 'jm_get_1)

    
(defn jm_add_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :hashMap) :jm_put_2 @l_name (GenericProfile/jnew_1 @l_name))
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_add_1 @l_name)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0)
        (JR/invoke this :jm_save_0)))
(JR/signature 'GenericProfiles :jm_add_1 "Ljava/lang/String;" 'jm_add_1)

    
(defn jm_remove_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :hashMap) :jm_remove_1 @l_name)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_remove_1 @l_name)
        (JR/invoke (JR/invoke this :jm_getDefaultListModelHelper_0) :jm_initDefaultModelList_0)
        (JR/invoke this :jm_save_0)))
(JR/signature 'GenericProfiles :jm_remove_1 "Ljava/lang/String;" 'jm_remove_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_set (volatile! nil) l_nameArray (volatile! nil) l_size (volatile! nil) l_genericProfile (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfilesData "NAME")))
        (vreset! l_set (JR/invoke (JR/fget this :hashMap) :jm_keySet_0))
        (vreset! l_nameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_nameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_genericProfile (JR/invoke (JR/fget this :hashMap) :jm_get_1 (JR/aget* @l_nameArray @l_index)))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_genericProfile :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'GenericProfiles :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_toXmlDoc_0 [this]
  (let [ l_document (volatile! nil) l_node (volatile! nil)]
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_0))
        (vreset! l_node (JR/invoke this :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_document :jm_appendChild_1 @l_node)
        @l_document))

    
(defn jm_save_0 [this]
  (let [ l_idFile (volatile! nil) l_idOutData (volatile! nil) l_documentString (volatile! nil)]
        (vreset! l_idFile (JR/jvm-new java.io.FileOutputStream (JR/fget this :fileName)))
        (vreset! l_idOutData (JR/jvm-new java.io.DataOutputStream @l_idFile))
        (vreset! l_documentString (JR/scall 'XmlDocumentHelper :jm_toString_1 (JR/invoke this :jm_toXmlDoc_0)))
        (JR/invoke @l_idOutData :jm_writeBytes_1 @l_documentString)))



