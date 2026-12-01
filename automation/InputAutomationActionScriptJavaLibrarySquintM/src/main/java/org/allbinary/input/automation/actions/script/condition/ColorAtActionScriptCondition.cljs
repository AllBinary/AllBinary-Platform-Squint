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
;; package org.allbinary.input.automation.actions.script.condition

(ns ColorAtActionScriptCondition (:require-macros [JR]))

(JR/register 'ColorAtActionScriptCondition 'BasicProfileActionScriptCondition '[ColorAtActionScriptConditionInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "If Color At")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :colorAtActionScriptConditionJPanel nil)
  (JR/fdefault this :point nil)
  (JR/fdefault this :colorRangeInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :colorRangeInterface (ColorRange/jnew_0))
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil) l_nodeList (volatile! nil) l_childNode (volatile! nil) l_string (volatile! nil) l_locationY (volatile! nil) l_locationX (volatile! nil) l_index (volatile! nil)]
        (BasicProfileActionScriptCondition/jinit_2 this (ColorAtActionScriptCondition/jstatic_NAME) @l_node) (jinitfields this)
        (JR/fset this :point (JR/jvm-new java.awt.Point 0 0))
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'ColorAtActionScriptConditionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "LOCATION_X")) 0)
                    (do
                    (vreset! l_locationX (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/fset (JR/fget this :point) :x (JR/s @l_locationX)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "LOCATION_Y")) 0)
                    (do
                    (vreset! l_locationY (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/fset (JR/fget this :point) :y (JR/s @l_locationY)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MIN_RED")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMinRed_1 (JR/s @l_string)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MAX_RED")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMaxRed_1 (JR/s @l_string)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MIN_GREEN")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMinGreen_1 (JR/s @l_string)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MAX_GREEN")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMaxGreen_1 (JR/s @l_string)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MIN_BLUE")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMinBlue_1 (JR/s @l_string)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'ColorAtActionScriptConditionData "MAX_BLUE")) 0)
                    (do
                    (vreset! l_string (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_setMaxBlue_1 (JR/s @l_string))))))))))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Color At Action Script Condition Node Null"))))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'ColorAtActionScriptCondition)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
        (BasicProfileActionScriptCondition/jinit_1 this (ColorAtActionScriptCondition/jstatic_NAME)) (jinitfields this)
        (JR/fset this :point (JR/jvm-new java.awt.Point 0 0))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ColorAtActionScriptCondition)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :colorAtActionScriptConditionJPanel (ColorAtActionScriptConditionJPanel/jnew_1 this))))

    
(defn jm_getPoint_0 [this]
  (let []
        (JR/fget this :point)))

    
(defn jm_setPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/fset this :point @l_point)))
(JR/signature 'ColorAtActionScriptCondition :jm_setPoint_1 "Ljava/awt/Point;" 'jm_setPoint_1)

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :colorAtActionScriptConditionJPanel) :jm_getColorAtActionJDialog_0) :jm_setVisible_1 true)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "LOCATION_X") (JR/s (JR/fget (JR/invoke this :jm_getPoint_0) :x)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "LOCATION_Y") (JR/s (JR/fget (JR/invoke this :jm_getPoint_0) :y)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MIN_RED") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMinRed_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MAX_RED") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMaxRed_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MIN_GREEN") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMinGreen_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MAX_GREEN") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMaxGreen_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MIN_BLUE") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMinBlue_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'ColorAtActionScriptConditionData "MAX_BLUE") (JR/s (JR/invoke (JR/invoke this :jm_getColorRangeInterface_0) :jm_getMaxBlue_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'BasicProfileActionScriptCondition this :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'ColorAtActionScriptConditionData "NAME") (JR/invoke this :jm_toHashMap_0)))
        @l_node))
(JR/signature 'ColorAtActionScriptCondition :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_shouldProcess_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_capturedBufferedImageCacheable (volatile! nil) l_bufferedImage (volatile! nil) l_automaticCacheInterface (volatile! nil) l_colorInteger (volatile! nil) l_colorCacheable (volatile! nil) l_color (volatile! nil)](JR/method
        (vreset! l_capturedBufferedImageCacheable (JR/invoke (JR/scall 'CapturedBufferedImagesCacheSingleton :jm_getInstance_0) :jm_get_1 (JR/s @l_frame)))
        (vreset! l_bufferedImage (JR/invoke @l_capturedBufferedImageCacheable :jm_getBufferedImage_0))
        (vreset! l_automaticCacheInterface (JR/scall 'ColorCacheFactory :jm_getInstance_0))
        (vreset! l_colorInteger (JR/s (JR/invoke @l_bufferedImage :jm_getRGB_2 (JR/fget (JR/invoke this :jm_getPoint_0) :x) (JR/fget (JR/invoke this :jm_getPoint_0) :y))))
        (vreset! l_colorCacheable (JR/invoke @l_automaticCacheInterface :jm_get_1 @l_colorInteger))
        (vreset! l_color (JR/invoke @l_colorCacheable :jm_getColor_0))
        (if (JR/invoke (JR/fget this :colorRangeInterface) :jm_isInRange_1 @l_color)
            (do
            (JR/jreturn (JR/invoke-super 'BasicProfileActionScriptCondition this :jm_shouldProcess_1 @l_frame))))
        false)))
(JR/signature 'ColorAtActionScriptCondition :jm_shouldProcess_1 "J" 'jm_shouldProcess_1)

    
(defn jm_log_0 [this]
  (let [ l_message (volatile! nil)]
        (vreset! l_message (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "getPoint(): ") :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getPoint_0))) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE)) :jm_append_1 (JR/to-string-of (JR/invoke this :jm_getColorRangeInterface_0)))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_message this "log")))

    
(defn jm_getColorRangeInterface_0 [this]
  (let []
        (JR/fget this :colorRangeInterface)))

    
(defn jm_setColorRangeInterface_1 [this p_colorRangeInterface]
  (let [ l_colorRangeInterface (volatile! p_colorRangeInterface)]
        (JR/fset this :colorRangeInterface @l_colorRangeInterface)))
(JR/signature 'ColorAtActionScriptCondition :jm_setColorRangeInterface_1 "Lorg/allbinary/media/image/analysis/ColorRangeInterface;" 'jm_setColorRangeInterface_1)



