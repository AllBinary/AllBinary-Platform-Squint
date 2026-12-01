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
;; package org.allbinary.input.automation.module.actions.script.condition.processors.output

(ns ImageActionScriptOutput (:require-macros [JR]))

(JR/register 'ImageActionScriptOutput 'BasicProfileActionScriptOutput '[ImageActionScriptOutputInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Captures")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :saved false)
  (JR/fdefault this :display false)
  (JR/fdefault this :imageTypes nil)
  (JR/fdefault this :actionScriptOutputJPanel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :saved false)
    (JR/fset this :display false)
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil) l_nodeList (volatile! nil) l_childNode (volatile! nil) l_booleanString (volatile! nil) l_index (volatile! nil)]
        (BasicProfileActionScriptOutput/jinit_2 this (ImageActionScriptOutput/jstatic_NAME) @l_node) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'ImageActionScriptOutputData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ImageActionScriptOutputData "SAVE")) 0)
                    (do
                    (vreset! l_booleanString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setSaved_1 (JR/invoke @l_booleanString :jm_booleanValue_0)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ImageActionScriptOutputData "DISPLAY")) 0)
                    (do
                    (vreset! l_booleanString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setSaved_1 (JR/invoke @l_booleanString :jm_booleanValue_0)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ImageActionScriptOutputData "TYPES")) 0)
                    (do
                    (JR/invoke this :jm_setImageTypes_1 (ImageTypes/jnew_1 @l_childNode)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Output Unknown Node")))))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Output Node Null"))))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (JR/fset this :actionScriptOutputJPanel (ImageActionScriptOutputJPanel/jnew_1 this)))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'ImageActionScriptOutput)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
        (BasicProfileActionScriptOutput/jinit_1 this (ImageActionScriptOutput/jstatic_NAME)) (jinitfields this)
        (JR/invoke this :jm_setImageTypes_1 (ImageTypes/jnew_0))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (JR/fset this :actionScriptOutputJPanel (ImageActionScriptOutputJPanel/jnew_1 this)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageActionScriptOutput)] (jinit_0 o) o))

    
(defn jm_getActionScriptOutputJPanel_0 [this]
  (let []
        (JR/fget this :actionScriptOutputJPanel)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ImageActionScriptOutputData "DISPLAY") (JR/s (JR/invoke this :jm_isDisplay_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ImageActionScriptOutputData "SAVE") (JR/s (JR/invoke this :jm_isSaved_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_newNode (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'BasicProfileActionScriptOutput this :jm_toXmlNode_1 @l_document))
        (vreset! l_newNode (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'ImageActionScriptOutputData "NAME") (JR/invoke this :jm_toHashMap_0)))
        (JR/invoke @l_newNode :jm_appendChild_1 (JR/invoke (JR/invoke this :jm_getImageTypes_0) :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 @l_newNode)
        @l_node))
(JR/signature 'ImageActionScriptOutput :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_process_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/scall 'ImageActionScriptOutputProcessor :jm_process_2 this @l_frame)))
(JR/signature 'ImageActionScriptOutput :jm_process_1 "Ljava/lang/Long;" 'jm_process_1)

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :actionScriptOutputJPanel) :jm_getCapturedImageActionJDialog_0) :jm_setVisible_1 true)))

    
(defn jm_isSaved_0 [this]
  (let []
        (JR/fget this :saved)))

    
(defn jm_setSaved_1 [this p_saved]
  (let [ l_saved (volatile! p_saved)]
        (JR/fset this :saved @l_saved)))
(JR/signature 'ImageActionScriptOutput :jm_setSaved_1 "Z" 'jm_setSaved_1)

    
(defn jm_isDisplay_0 [this]
  (let []
        (JR/fget this :display)))

    
(defn jm_setDisplay_1 [this p_display]
  (let [ l_display (volatile! p_display)]
        (JR/fset this :display @l_display)))
(JR/signature 'ImageActionScriptOutput :jm_setDisplay_1 "Z" 'jm_setDisplay_1)

    
(defn jm_future_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Is Save: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isSaved_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Is Display: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isDisplay_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getImageTypes_0)))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_log_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke this :jm_future_toString_0) this "log")))

    
(defn jm_getImageTypes_0 [this]
  (let []
        (JR/fget this :imageTypes)))

    
(defn jm_setImageTypes_1 [this p_imageTypes]
  (let [ l_imageTypes (volatile! p_imageTypes)]
        (JR/fset this :imageTypes @l_imageTypes)))
(JR/signature 'ImageActionScriptOutput :jm_setImageTypes_1 "Lorg/allbinary/input/automation/module/actions/script/condition/processors/output/ImageTypes;" 'jm_setImageTypes_1)



