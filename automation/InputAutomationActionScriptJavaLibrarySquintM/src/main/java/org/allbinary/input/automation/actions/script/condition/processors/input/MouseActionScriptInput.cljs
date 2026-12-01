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
;; package org.allbinary.input.automation.actions.script.condition.processors.input

(ns MouseActionScriptInput (:require-macros [JR]))

(JR/register 'MouseActionScriptInput 'BasicProfileActionScriptInput '[MouseActionScriptInputInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Mouse")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :point nil)
  (JR/fdefault this :buttons 0)
  (JR/fdefault this :mouseActionScriptInputJPanel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil) l_nodeList (volatile! nil) l_childNode (volatile! nil) l_mouseXNode (volatile! nil) l_mouseXString (volatile! nil) l_mouseXInteger (volatile! nil) l_mouseYNode (volatile! nil) l_mouseYString (volatile! nil) l_mouseYInteger (volatile! nil) l_newPoint (volatile! nil) l_buttons (volatile! nil) l_index (volatile! nil)]
        (BasicProfileActionScriptInput/jinit_2 this (MouseActionScriptInput/jstatic_NAME) @l_node) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/fset this :point (JR/jvm-new java.awt.Point))
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'MouseActionScriptInputData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'MouseActionScriptInputData "BUTTONS")) 0)
                    (do
                    (vreset! l_buttons (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setButtonClicks_1 (JR/invoke (JR/s @l_buttons) :jm_intValue_0)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'MouseActionScriptInputData "MOVE")) 0)
                    (do
                    (vreset! l_mouseXNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'MouseActionScriptInputData "MOVE_X") (JR/invoke @l_childNode :jm_getChildNodes_0)))
                    (vreset! l_mouseXString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_mouseXNode))
                    (vreset! l_mouseXInteger (JR/s @l_mouseXString))
                    (vreset! l_mouseYNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'MouseActionScriptInputData "MOVE_Y") (JR/invoke @l_childNode :jm_getChildNodes_0)))
                    (vreset! l_mouseYString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_mouseYNode))
                    (vreset! l_mouseYInteger (JR/s @l_mouseYString))
                    (vreset! l_newPoint (JR/jvm-new java.awt.Point (JR/invoke @l_mouseXInteger :jm_intValue_0) (JR/invoke @l_mouseYInteger :jm_intValue_0)))
                    (JR/invoke this :jm_setPoint_1 @l_newPoint))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Input Unknown Node"))))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Input Node Null"))))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (JR/fset this :mouseActionScriptInputJPanel (MouseActionScriptInputJPanel/jnew_1 this)))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'MouseActionScriptInput)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
        (BasicProfileActionScriptInput/jinit_1 this (MouseActionScriptInput/jstatic_NAME)) (jinitfields this)
        (JR/fset this :point (JR/jvm-new java.awt.Point))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (JR/fset this :mouseActionScriptInputJPanel (MouseActionScriptInputJPanel/jnew_1 this)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MouseActionScriptInput)] (jinit_0 o) o))

    
(defn jm_setPoint_1 [this p_point]
  (let [ l_point (volatile! p_point)]
        (JR/fset this :point @l_point)))
(JR/signature 'MouseActionScriptInput :jm_setPoint_1 "Ljava/awt/Point;" 'jm_setPoint_1)

    
(defn jm_getPoint_0 [this]
  (let []
        (JR/fget this :point)))

    
(defn jm_getButtonClicks_0 [this]
  (let []
        (JR/fget this :buttons)))

    
(defn jm_setButtonClicks_1 [this p_buttons]
  (let [ l_buttons (volatile! p_buttons)]
        (JR/fset this :buttons @l_buttons)))
(JR/signature 'MouseActionScriptInput :jm_setButtonClicks_1 "I" 'jm_setButtonClicks_1)

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :mouseActionScriptInputJPanel) :jm_getMouseActionJDialog_0) :jm_setVisible_1 true)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'MouseActionScriptInputData "BUTTONS") (JR/s (JR/invoke this :jm_getButtonClicks_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_mouseNode (volatile! nil) l_hashMap (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'BasicProfileActionScriptInput this :jm_toXmlNode_1 @l_document))
        (vreset! l_mouseNode (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'MouseActionScriptInputData "NAME") (JR/invoke this :jm_toHashMap_0)))
        (JR/invoke @l_node :jm_appendChild_1 @l_mouseNode)
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'MouseActionScriptInputData "MOVE_X") (JR/s (JR/fget (JR/invoke this :jm_getPoint_0) :x)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'MouseActionScriptInputData "MOVE_Y") (JR/s (JR/fget (JR/invoke this :jm_getPoint_0) :y)))
        (JR/invoke @l_mouseNode :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'MouseActionScriptInputData "MOVE") @l_hashMap))
        @l_node))
(JR/signature 'MouseActionScriptInput :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_process_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/scall 'MouseInputAutomationProcessor :jm_process_1 this)))
(JR/signature 'MouseActionScriptInput :jm_process_1 "Ljava/lang/Long;" 'jm_process_1)

    
(defn jm_log_0 [this]
  (let [ l_buttonStringBuffer (volatile! nil) l_booleanFactory (volatile! nil)]
        (vreset! l_buttonStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_buttonStringBuffer :jm_append_1 "1: ")
        (vreset! l_booleanFactory (JR/scall 'BooleanFactory :jm_getInstance_0))
        (if (not (JR/eq (bit-and (JR/invoke this :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON1_MASK) 0))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :TRUE_STRING)))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :FALSE_STRING))))
        (JR/invoke @l_buttonStringBuffer :jm_append_1 " 2: ")
        (if (not (JR/eq (bit-and (JR/invoke this :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON2_MASK) 0))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :TRUE_STRING)))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :FALSE_STRING))))
        (JR/invoke @l_buttonStringBuffer :jm_append_1 " 3: ")
        (if (not (JR/eq (bit-and (JR/invoke this :jm_getButtonClicks_0) java.awt.event.InputEvent/BUTTON3_MASK) 0))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :TRUE_STRING)))
            (do
            (JR/invoke @l_buttonStringBuffer :jm_append_1 (JR/fget @l_booleanFactory :FALSE_STRING))))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s (str (JR/s (str (JR/s "Input Type: ") (JR/s (JR/invoke (JR/invoke this :jm_getInputRobotInterface_0) :jm_getName_0)))) (JR/s " Point: "))) (JR/s (JR/invoke this :jm_getPoint_0)))) (JR/s " Buttons Clicked: "))) (JR/s (JR/to-string-of @l_buttonStringBuffer))) this "log")))



