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
;; package org.allbinary.logic.communication.log.config

(ns LogConfig (:require-macros [JR]))

(JR/register 'LogConfig nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :isEnabled false)
  (JR/fdefault this :name nil)
  (JR/fdefault this :description nil)
  (JR/fdefault this :path nil)
  (JR/fdefault this :fileName nil)
  this)

    
(defn jinit_4 [this p_aName p_aDescription p_aPath p_aFileName]
  (let [ l_aName (volatile! p_aName) l_aDescription (volatile! p_aDescription) l_aPath (volatile! p_aPath) l_aFileName (volatile! p_aFileName)]
    nil (jinitfields this)
        (JR/fset this :isEnabled false)
        (JR/fset this :name @l_aName)
        (JR/fset this :description @l_aDescription)
        (JR/fset this :path @l_aPath)
        (JR/fset this :fileName @l_aFileName))
  this)

(defn jnew_4 [p_aName p_aDescription p_aPath p_aFileName ]
  (let [o (JR/alloc 'LogConfig)] (jinit_4 o p_aName p_aDescription p_aPath p_aFileName) o))

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_enabledValueNode (volatile! nil) l_isEnabledString (volatile! nil) l_logConfigData (volatile! nil) l_nameValueNode (volatile! nil) l_descriptionValueNode (volatile! nil) l_fileValueNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_enabledValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :ENABLE) (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_isEnabledString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_enabledValueNode))
        (JR/fset this :isEnabled (JR/invoke (JR/scall 'BooleanUtil :jm_getInstance_0) :jm_getFromString_1 @l_isEnabledString))
        (vreset! l_logConfigData (JR/scall 'LogConfigData :jm_getInstance_0))
        (vreset! l_nameValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_logConfigData :NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_nameValueNode))
        (vreset! l_descriptionValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_logConfigData :DESCRIPTION) (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :description (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_descriptionValueNode))
        (vreset! l_fileValueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_logConfigData :FILE) (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :fileName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_fileValueNode)))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'LogConfig)] (jinit_1 o p_node) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_isEnabled_0 [this]
  (let []
        (JR/fget this :isEnabled)))

    
(defn jm_enable_0 [this]
  (let []
        (JR/fset this :isEnabled true)))

    
(defn jm_disable_0 [this]
  (let []
        (JR/fset this :isEnabled false)))

    
(defn jm_getDescription_0 [this]
  (let []
        (JR/fget this :description)))

    
(defn jm_getFileName_0 [this]
  (let []
        (JR/fget this :fileName)))

    
(defn jm_setName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :name @l_value)))
(JR/signature 'LogConfig :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_setDescription_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :description @l_value)))
(JR/signature 'LogConfig :jm_setDescription_1 "Ljava/lang/String;" 'jm_setDescription_1)

    
(defn jm_setPath_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :path @l_value)))
(JR/signature 'LogConfig :jm_setPath_1 "Ljava/lang/String;" 'jm_setPath_1)

    
(defn jm_setFileName_1 [this p_value]
  (let [ l_value (volatile! p_value)]
        (JR/fset this :fileName @l_value)))
(JR/signature 'LogConfig :jm_setFileName_1 "Ljava/lang/String;" 'jm_setFileName_1)

    
(defn jm_getDoc_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_file (volatile! nil) l_document (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getFileName_0))
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
        (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 (AbFileLocalInputStream/jnew_1 @l_file)))
        @l_document))

    
(defn jm_getTypeVector_0 [this]
  (let [ l_logKeyVector (volatile! nil) l_document (volatile! nil) l_logConfigTypesNodeList (volatile! nil) l_logConfigTypesNode (volatile! nil) l_logConfigTypeNodeVector (volatile! nil) l_size (volatile! nil) l_node (volatile! nil) l_logType (volatile! nil) l_i (volatile! nil)]
        (vreset! l_logKeyVector (BasicArrayListD/jnew_0))
        (vreset! l_document (JR/invoke this :jm_getDoc_0))
        (vreset! l_logConfigTypesNodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/fget (JR/scall 'LogConfigTypesData :jm_getInstance_0) :NAME)))
        (vreset! l_logConfigTypesNode (JR/invoke @l_logConfigTypesNodeList :jm_item_1 0))
        (vreset! l_logConfigTypeNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'LogConfigTypeData :jm_getInstance_0) :NAME) (JR/invoke @l_logConfigTypesNode :jm_getChildNodes_0)))
        (vreset! l_size (JR/invoke @l_logConfigTypeNodeVector :jm_size_0))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i @l_size) (do (JR/vinc l_i 1 :int false))
            (vreset! l_node (JR/invoke @l_logConfigTypeNodeVector :jm_get_1 @l_i))
            (vreset! l_logType (JR/scall 'LogConfigTypes :jm_getInstance_1 @l_node))
            (JR/invoke @l_logKeyVector :jm_add_1 @l_logType)))
        @l_logKeyVector))



