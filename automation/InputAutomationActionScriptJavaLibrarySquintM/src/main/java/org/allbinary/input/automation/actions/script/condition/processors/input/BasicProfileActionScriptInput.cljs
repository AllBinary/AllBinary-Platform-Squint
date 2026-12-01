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

(ns BasicProfileActionScriptInput (:require-macros [JR]))

(JR/register 'BasicProfileActionScriptInput 'BasicProfileActionScriptProcessor '[ProfileActionScriptInputInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :inputRobotInterface nil)
  (JR/fdefault this :time 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_label p_node]
  (let [ l_label (volatile! p_label) l_node (volatile! p_node) l_actionNode (volatile! nil) l_inputTypeString (volatile! nil) l_timeNode (volatile! nil) l_delayString (volatile! nil)]
        (BasicProfileActionScriptProcessor/jinit_2 this @l_label @l_node) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :commonStrings) :START)) (JR/s @l_label)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'GenericProfileActionScriptInputData "TYPE") (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_inputTypeString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_actionNode))
        (vreset! l_timeNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/sget 'GenericProfileActionScriptInputData "DELAY") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_timeNode)
            (do
            (vreset! l_delayString (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_timeNode))
            (JR/invoke this :jm_setTime_1 (JR/invoke (JR/s @l_delayString) :jm_intValue_0)))
            (do
            (JR/invoke this :jm_setTime_1 0)))
        (JR/invoke this :jm_setInputRobotInterface_1 (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_1 @l_inputTypeString)))
  this)

(defn jnew_2 [p_label p_node ]
  (let [o (JR/alloc 'BasicProfileActionScriptInput)] (jinit_2 o p_label p_node) o))

    
(defn jinit_1 [this p_label]
  (let [ l_label (volatile! p_label) l_inputRobotFactory (volatile! nil) l_hashtable (volatile! nil) l_set (volatile! nil) l_iterator (volatile! nil)]
        (BasicProfileActionScriptProcessor/jinit_1 this @l_label) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/fget (JR/fget this :commonStrings) :START)) (JR/s @l_label)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (vreset! l_inputRobotFactory (JR/scall 'InputRobotFactory :jm_getInstance_0))
        (vreset! l_hashtable (JR/invoke @l_inputRobotFactory :jm_get_0))
        (vreset! l_set (JR/invoke @l_hashtable :jm_keySet_0))
        (vreset! l_iterator (JR/invoke @l_set :jm_iterator_0))
        (JR/invoke this :jm_setInputRobotInterface_1 (JR/invoke @l_inputRobotFactory :jm_get_1 (JR/invoke @l_iterator :jm_next_0)))
        (JR/invoke this :jm_setTime_1 0))
  this)

(defn jnew_1 [p_label ]
  (let [o (JR/alloc 'BasicProfileActionScriptInput)] (jinit_1 o p_label) o))

    
(defn jm_getTime_0 [this]
  (let []
        (JR/fget this :time)))

    
(defn jm_setTime_1 [this p_time]
  (let [ l_time (volatile! p_time)]
        (JR/fset this :time @l_time)))
(JR/signature 'BasicProfileActionScriptInput :jm_setTime_1 "I" 'jm_setTime_1)

    
(defn jm_BasicProfileActionScriptInput_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'GenericProfileActionScriptInputData "TYPE") (JR/invoke (JR/invoke this :jm_getInputRobotInterface_0) :jm_getName_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'GenericProfileActionScriptInputData "DELAY") (JR/s (JR/invoke this :jm_getTime_0)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'GenericProfileActionScriptInputData "NAME") (JR/invoke this :jm_BasicProfileActionScriptInput_toHashMap_0)))
        @l_node))
(JR/signature 'BasicProfileActionScriptInput :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_setInputRobotInterface_1 [this p_inputRobotInterface]
  (let [ l_inputRobotInterface (volatile! p_inputRobotInterface)]
        (JR/fset this :inputRobotInterface @l_inputRobotInterface)))
(JR/signature 'BasicProfileActionScriptInput :jm_setInputRobotInterface_1 "Lorg/allbinary/input/automation/robot/InputRobotInterface;" 'jm_setInputRobotInterface_1)

    
(defn jm_getInputRobotInterface_0 [this]
  (let []
        (JR/fget this :inputRobotInterface)))

    
(defn jm_toString_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke-super 'BasicProfileActionScriptProcessor this :jm_toString_0))
        (JR/invoke @l_stringBuffer :jm_append_1 " Input Type: ")
        (if (some? (JR/invoke this :jm_getInputRobotInterface_0))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/invoke this :jm_getInputRobotInterface_0) :jm_getName_0)))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :NULL_STRING))))
        (JR/invoke @l_stringBuffer :jm_append_1 " Time: ")
        (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke this :jm_getTime_0))
        (JR/to-string-of @l_stringBuffer)))



