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

(ns KeyboardActionScriptInput (:require-macros [JR]))

(JR/register 'KeyboardActionScriptInput 'BasicProfileActionScriptInput '[KeyboardActionScriptInputInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Keyboard")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :keyArray nil)
  (JR/fdefault this :keyboardActionScriptInputJPanel nil)
  (JR/fdefault this :press false)
  (JR/fdefault this :release false)
  (JR/fdefault this :delayBetweenKeys 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :keyArray (JR/afrom "Object" 1 [(JR/scall 'KeySingletonFactory :jm_getInstance_1 java.awt.event.KeyEvent/VK_0)]))
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil) l_nodeList (volatile! nil) l_vector (volatile! nil) l_childNode (volatile! nil) l_value (volatile! nil) l_time (volatile! nil) l_keyString (volatile! nil) l_index (volatile! nil)]
        (BasicProfileActionScriptInput/jinit_2 this (KeyboardActionScriptInput/jstatic_NAME) @l_node) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'KeyboardActionScriptInputData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionNode :jm_getChildNodes_0))
            (vreset! l_vector (BasicArrayListD/jnew_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_startsWith_1 (JR/sget 'KeyboardActionScriptInputData "KEY"))
                    (do
                    (vreset! l_keyString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke @l_vector :jm_add_1 (JR/s @l_keyString)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'KeyboardActionScriptInputData "DELAY_BETWEEN_KEYS")) 0)
                    (do
                    (vreset! l_time (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setDelayBetweenKeys_1 (JR/invoke (JR/s @l_time) :jm_intValue_0)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'KeyboardActionScriptInputData "PRESS")) 0)
                    (do
                    (vreset! l_value (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setPress_1 (JR/s @l_value)))
                    (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'KeyboardActionScriptInputData "RELEASE")) 0)
                    (do
                    (vreset! l_value (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setRelease_1 (JR/s @l_value)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Input Unknown Node")))))))))
            (JR/invoke this :jm_setKeyArray_1 (JR/invoke @l_vector :jm_toArrayType_1 (JR/anew "Object" 1 (JR/invoke @l_vector :jm_size_0)))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Action Script Input Node Null"))))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (if (and (not (JR/invoke this :jm_isPress_0)) (not (JR/invoke this :jm_isRelease_0)))
            (do
            (JR/invoke this :jm_setNormal_0)))
        (JR/fset this :keyboardActionScriptInputJPanel (KeyboardActionScriptInputJPanel/jnew_1 this)))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'KeyboardActionScriptInput)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
        (BasicProfileActionScriptInput/jinit_1 this (KeyboardActionScriptInput/jstatic_NAME)) (jinitfields this)
        (if (and (not (JR/invoke this :jm_isPress_0)) (not (JR/invoke this :jm_isRelease_0)))
            (do
            (JR/invoke this :jm_setNormal_0)))
        (JR/invoke this :jm_setAllowsChildren_1 false)
        (JR/invoke this :jm_setTime_1 120)
        (JR/fset this :keyboardActionScriptInputJPanel (KeyboardActionScriptInputJPanel/jnew_1 this)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'KeyboardActionScriptInput)] (jinit_0 o) o))

    
(defn jm_getDelayBetweenKeys_0 [this]
  (let []
        (JR/fget this :delayBetweenKeys)))

    
(defn jm_setDelayBetweenKeys_1 [this p_delayBetweenKeys]
  (let [ l_delayBetweenKeys (volatile! p_delayBetweenKeys)]
        (JR/fset this :delayBetweenKeys @l_delayBetweenKeys)))
(JR/signature 'KeyboardActionScriptInput :jm_setDelayBetweenKeys_1 "I" 'jm_setDelayBetweenKeys_1)

    
(defn jm_isPress_0 [this]
  (let []
        (JR/fget this :press)))

    
(defn jm_setPress_1 [this p_press]
  (let [ l_press (volatile! p_press)]
        (JR/fset this :press @l_press)))
(JR/signature 'KeyboardActionScriptInput :jm_setPress_1 "Z" 'jm_setPress_1)

    
(defn jm_isRelease_0 [this]
  (let []
        (JR/fget this :release)))

    
(defn jm_setRelease_1 [this p_release]
  (let [ l_release (volatile! p_release)]
        (JR/fset this :release @l_release)))
(JR/signature 'KeyboardActionScriptInput :jm_setRelease_1 "Z" 'jm_setRelease_1)

    
(defn jm_isNormal_0 [this]
  (let []
        (and (JR/invoke this :jm_isRelease_0) (JR/invoke this :jm_isPress_0))))

    
(defn jm_setNormal_0 [this]
  (let []
        (JR/invoke this :jm_setPress_1 true)
        (JR/invoke this :jm_setRelease_1 true)))

    
(defn jm_getKeyArray_0 [this]
  (let []
        (JR/fget this :keyArray)))

    
(defn jm_setKeyArray_1 [this p_keyArray]
  (let [ l_keyArray (volatile! p_keyArray)]
        (if (some? @l_keyArray)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s (JR/alen @l_keyArray))) this "setKeyArray")))
        (JR/fset this :keyArray @l_keyArray)))
(JR/signature 'KeyboardActionScriptInput :jm_setKeyArray_1 "[Ljava/lang/Integer;" 'jm_setKeyArray_1)

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :keyboardActionScriptInputJPanel) :jm_getKeyActionJDialog_0) :jm_setVisible_1 true)))

    
(defn jm_getText_0 [this]
  (let []
        (KeyboardActionScriptInput/jm_getText_1 (JR/invoke this :jm_getKeyArray_0))))

    
(defn jm_setText_1 [this p_text]
  (let [ l_text (volatile! p_text) l_integerArray (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s @l_text)) this "setText")
        (vreset! l_integerArray (JR/invoke this :jm_integerArrayValue_1 @l_text))
        (JR/invoke this :jm_setKeyArray_1 @l_integerArray)))
(JR/signature 'KeyboardActionScriptInput :jm_setText_1 "Ljava/lang/String;" 'jm_setText_1)

    
(defn jm_getText_1 [p_integerArray]
  (let [this nil l_integerArray (volatile! p_integerArray) l_index (volatile! nil) l_stringBuffer (volatile! nil) l_nextInteger (volatile! nil)]
        (vreset! l_index 0)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/jwhile false false (< @l_index (JR/alen @l_integerArray))
            (vreset! l_nextInteger (JR/aget* @l_integerArray @l_index))
            (if (JR/scall 'KeyUtil :jm_isNormallyDisplayed_1 @l_nextInteger)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (java.awt.event.KeyEvent/getKeyText @l_nextInteger)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (str (JR/s (str (JR/s "&#") (JR/s @l_nextInteger))) (JR/s ";")))))
            (JR/vinc l_index 1 :int false))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_integerArrayValue_1 [this p_text]
  (let [ l_text (volatile! p_text) l_vector (volatile! nil) l_index (volatile! nil) l_aChar (volatile! nil) l_endIndex (volatile! nil) l_nextCharString (volatile! nil) l_integerArray (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START)) (JR/s @l_text)) this "integerArrayValue")
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_index 0)
        (JR/jwhile false true (< @l_index (JR/slength @l_text))
            (vreset! l_aChar (JR/char-at @l_text @l_index))
            (if (== (JR/c2i @l_aChar) (JR/c2i \&))
                (do
                (if (== (JR/c2i (JR/char-at @l_text (int (JR/unchecked-add @l_index 1)))) (JR/c2i \#))
                    (do
                    (vreset! l_endIndex (JR/invoke @l_text :jm_indexOf_2 \; (int (JR/unchecked-add @l_index 1))))
                    (if (not (== @l_endIndex (int (JR/unchecked-negate (JR/c2i 1)))))
                        (do
                        (vreset! l_nextCharString (JR/invoke @l_text :jm_substring_2 (int (JR/unchecked-add @l_index 2)) @l_endIndex))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) (JR/s " Char String: "))) (JR/s @l_nextCharString)) this "integerArrayValue")
                        (JR/invoke @l_vector :jm_add_1 (JR/s (JR/invoke @l_nextCharString :jm_substring_2 @l_index (JR/slength @l_nextCharString))))
                        (vreset! l_index (int (JR/unchecked-add (int (JR/unchecked-add @l_index (JR/slength @l_nextCharString))) 3)))
                        (JR/jcontinue)))))))
            (JR/invoke @l_vector :jm_add_1 (JR/invoke (JR/scall 'KeySingletonFactory :jm_getHashtable_0) :jm_get_1 (JR/cs @l_aChar)))
            (JR/vinc l_index 1 :int false))
        (vreset! l_integerArray (JR/invoke @l_vector :jm_toArrayType_1 (JR/anew "Object" 1 (JR/invoke @l_vector :jm_size_0))))
        @l_integerArray))
(JR/signature 'KeyboardActionScriptInput :jm_integerArrayValue_1 "Ljava/lang/String;" 'jm_integerArrayValue_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil) l_index (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getKeyArray_0))) (do (JR/vinc l_index 1 :int false))
            (JR/invoke @l_hashMap :jm_put_2 (str (JR/s (JR/sget 'KeyboardActionScriptInputData "KEY")) (JR/s @l_index)) (JR/s (JR/aget* (JR/invoke this :jm_getKeyArray_0) @l_index)))))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'KeyboardActionScriptInputData "DELAY_BETWEEN_KEYS") (JR/s (JR/invoke this :jm_getDelayBetweenKeys_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'KeyboardActionScriptInputData "PRESS") (JR/s (JR/invoke this :jm_isPress_0)))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'KeyboardActionScriptInputData "RELEASE") (JR/s (JR/invoke this :jm_isRelease_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'BasicProfileActionScriptInput this :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'KeyboardActionScriptInputData "NAME") (JR/invoke this :jm_toHashMap_0)))
        @l_node))
(JR/signature 'KeyboardActionScriptInput :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_process_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/scall 'KeyboardInputAutomationProcessor :jm_process_1 this)))
(JR/signature 'KeyboardActionScriptInput :jm_process_1 "Ljava/lang/Long;" 'jm_process_1)

    
(defn jm_log_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of this) this "log")))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'BasicProfileActionScriptInput this :jm_toString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Text: ")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke this :jm_getText_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " isPress: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isPress_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " isRelease: ")
        (JR/invoke @l_stringBuffer :jm_appendboolean_1 (JR/invoke this :jm_isRelease_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Between Key Delay: ")
        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/invoke this :jm_getDelayBetweenKeys_0))
        (JR/to-string-of @l_stringBuffer)))



