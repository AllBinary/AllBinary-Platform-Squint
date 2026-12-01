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

(ns TimeIntervalActionScriptCondition (:require-macros [JR]))

(JR/register 'TimeIntervalActionScriptCondition 'BasicProfileActionScriptCondition '[TimeIntervalActionScriptConditionInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Time Interval")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :timeIntervalActionScriptConditionJPanel nil)
  (JR/fdefault this :timeHelper nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_actionNode (volatile! nil) l_nodeList (volatile! nil) l_childNode (volatile! nil) l_interval (volatile! nil) l_index (volatile! nil)]
        (BasicProfileActionScriptCondition/jinit_2 this (TimeIntervalActionScriptCondition/jstatic_NAME) @l_node) (jinitfields this)
        (vreset! l_actionNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'TimeIntervalActionScriptConditionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_childNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (== (JR/invoke (JR/invoke @l_childNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'TimeIntervalActionScriptConditionData "TIME")) 0)
                    (do
                    (vreset! l_interval (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_childNode))
                    (JR/invoke this :jm_setTimeDelayHelper_1 (TimeDelayHelper/jnew_1 (JR/s @l_interval))))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "Time Interval Action Script Condition Unknown Node")))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Time Interval Action Script Condition Node Null"))))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'TimeIntervalActionScriptCondition)] (jinit_1 o p_node) o))

    
(defn jinit_0 [this]
  (let []
        (BasicProfileActionScriptCondition/jinit_1 this (TimeIntervalActionScriptCondition/jstatic_NAME)) (jinitfields this)
        (JR/invoke this :jm_setTimeDelayHelper_1 (TimeDelayHelper/jnew_1 0))
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TimeIntervalActionScriptCondition)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/fset this :timeIntervalActionScriptConditionJPanel (TimeIntervalActionScriptConditionJPanel/jnew_1 this))))

    
(defn jm_showDialog_0 [this]
  (let []
        (JR/invoke (JR/invoke (JR/fget this :timeIntervalActionScriptConditionJPanel) :jm_getTimeIntervalActionJDialog_0) :jm_setVisible_1 true)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'TimeIntervalActionScriptConditionData "TIME") (JR/s (JR/fget (JR/fget this :timeHelper) :delay)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/invoke-super 'BasicProfileActionScriptCondition this :jm_toXmlNode_1 @l_document))
        (JR/invoke @l_node :jm_appendChild_1 (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'TimeIntervalActionScriptConditionData "NAME") (JR/invoke this :jm_toHashMap_0)))
        @l_node))
(JR/signature 'TimeIntervalActionScriptCondition :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_log_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Time Interval: ") (JR/s (JR/fget (JR/fget this :timeHelper) :delay))) this "log")))

    
(defn jm_getTimeDelayHelper_0 [this]
  (let []
        (JR/fget this :timeHelper)))

    
(defn jm_setTimeDelayHelper_1 [this p_timeHelper]
  (let [ l_timeHelper (volatile! p_timeHelper)]
        (JR/fset this :timeHelper @l_timeHelper)))
(JR/signature 'TimeIntervalActionScriptCondition :jm_setTimeDelayHelper_1 "Lorg/allbinary/time/TimeDelayHelper;" 'jm_setTimeDelayHelper_1)

    
(defn jm_shouldProcess_1 [this p_frame]
  (let [ l_frame (volatile! p_frame) l_timeHelper (volatile! nil)](JR/method
        (vreset! l_timeHelper (JR/invoke this :jm_getTimeDelayHelper_0))
        (if (JR/invoke @l_timeHelper :jm_isTimeTNT_0)
            (do
            (JR/invoke @l_timeHelper :jm_setStartTimeTNT_0)
            (JR/jreturn (JR/invoke-super 'BasicProfileActionScriptCondition this :jm_shouldProcess_1 @l_frame))))
        false)))
(JR/signature 'TimeIntervalActionScriptCondition :jm_shouldProcess_1 "Ljava/lang/Long;" 'jm_shouldProcess_1)



