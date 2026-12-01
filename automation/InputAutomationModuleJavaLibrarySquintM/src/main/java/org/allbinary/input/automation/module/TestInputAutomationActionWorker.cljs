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
;; package org.allbinary.input.automation.module

(ns TestInputAutomationActionWorker (:require-macros [JR]))

(JR/register 'TestInputAutomationActionWorker 'AbstractInputAutomationWorker '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :sleep 0)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_4 [this p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface]
  (let [ l_sleep (volatile! p_sleep) l_inputAutomationActionInterface (volatile! p_inputAutomationActionInterface) l_imageComparatorConstraintsInterface (volatile! p_imageComparatorConstraintsInterface) l_motionRectangleConstraintsInterface (volatile! p_motionRectangleConstraintsInterface)]
        (AbstractInputAutomationWorker/jinit_1 this @l_inputAutomationActionInterface) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "BasicTestAttackWorder" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/fset this :sleep @l_sleep))
  this)

(defn jnew_4 [p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface ]
  (let [o (JR/alloc 'TestInputAutomationActionWorker)] (jinit_4 o p_sleep p_inputAutomationActionInterface p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface) o))

    
(defn jm_processBetweenWorkers_0 [this]
  (let []
        (java.lang.Thread/sleep 2000)))

    
(defn jm_process_0 [this]
  (let [ l_hashtable (volatile! nil) l_set (volatile! nil) l_inputTypeNameArray (volatile! nil) l_size (volatile! nil) l_inputTypeNameString (volatile! nil) l_robot (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (vreset! l_hashtable (JR/invoke (JR/scall 'InputRobotFactory :jm_getInstance_0) :jm_get_0))
        (vreset! l_set (JR/invoke @l_hashtable :jm_keySet_0))
        (vreset! l_inputTypeNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_inputTypeNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_inputTypeNameString (JR/aget* @l_inputTypeNameArray @l_index))
            (vreset! l_robot (JR/invoke @l_hashtable :jm_get_1 @l_inputTypeNameString))
            (if (> (JR/fget this :sleep) 0)
                (do
                (java.lang.Thread/sleep (JR/fget this :sleep))))))))



