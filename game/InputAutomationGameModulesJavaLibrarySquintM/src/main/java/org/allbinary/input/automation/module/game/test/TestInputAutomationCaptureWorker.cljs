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
;; package org.allbinary.input.automation.module.game.test

(ns TestInputAutomationCaptureWorker (:require-macros [JR]))

(JR/register 'TestInputAutomationCaptureWorker 'AbstractInputAutomationWorker '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :genericProfileActions nil)
  (JR/fdefault this :MESSAGE nil)
  (JR/fdefault this :PROCESS_DATA_WORKER_RESULTS nil)
  (JR/fdefault this :IMAGE_AVAILABLE_SO_PROCESSING nil)
  (JR/fdefault this :IMAGE_NOT_AVAILABLE nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :MESSAGE "GenericInputAutomationCaptureWorker")
    (JR/fset this :PROCESS_DATA_WORKER_RESULTS "processDataWorkerResults")
    (JR/fset this :IMAGE_AVAILABLE_SO_PROCESSING "Image Available so processing")
    (JR/fset this :IMAGE_NOT_AVAILABLE "Image Not Available")
  this)

    
(defn jinit_4 [this p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface]
  (let [ l_inputAutomationActionInterface (volatile! p_inputAutomationActionInterface) l_genericProfileActions (volatile! p_genericProfileActions) l_imageComparatorConstraintsInterface (volatile! p_imageComparatorConstraintsInterface) l_motionRectangleConstraintsInterface (volatile! p_motionRectangleConstraintsInterface)]
        (AbstractInputAutomationWorker/jinit_1 this @l_inputAutomationActionInterface) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :MESSAGE) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_setGenericProfileActions_1 @l_genericProfileActions))
  this)

(defn jnew_4 [p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface ]
  (let [o (JR/alloc 'TestInputAutomationCaptureWorker)] (jinit_4 o p_inputAutomationActionInterface p_genericProfileActions p_imageComparatorConstraintsInterface p_motionRectangleConstraintsInterface) o))

    
(defn jm_processDataWorkerResults_0 [this]
  (let [ l_cacheInterface (volatile! nil) l_anyType (volatile! nil) l_hashMap (volatile! nil) l_set (volatile! nil) l_actionNameArray (volatile! nil) l_size (volatile! nil) l_actionNameString (volatile! nil) l_genericProfileAction (volatile! nil) l_genericProfileActionScript (volatile! nil) l_vector (volatile! nil) l_index (volatile! nil)]
        (vreset! l_cacheInterface (JR/scall 'CapturedBufferedImagesCacheSingleton :jm_getInstance_0))
        (if (> (JR/invoke (JR/invoke @l_cacheInterface :jm_keySet_0) :jm_size_0) 0)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :IMAGE_AVAILABLE_SO_PROCESSING) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
            (vreset! l_anyType (JR/aget* (JR/invoke (JR/invoke @l_cacheInterface :jm_keySet_0) :jm_toArray_0) 0))
            (vreset! l_hashMap (JR/invoke (JR/invoke this :jm_getGenericProfileActions_0) :jm_getHashMap_0))
            (vreset! l_set (JR/invoke @l_hashMap :jm_keySet_0))
            (vreset! l_actionNameArray (JR/invoke @l_set :jm_toArray_0))
            (vreset! l_size (JR/alen @l_actionNameArray))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (vreset! l_actionNameString (JR/aget* @l_actionNameArray @l_index))
                (vreset! l_genericProfileAction (JR/invoke @l_hashMap :jm_get_1 @l_actionNameString))
                (vreset! l_genericProfileActionScript (JR/invoke @l_genericProfileAction :jm_getGenericProfileActionScript_0))
                (vreset! l_vector (JR/invoke @l_genericProfileActionScript :jm_getProfileActionConditionInterfaceVector_0))))
            (JR/invoke @l_cacheInterface :jm_get_1 @l_anyType))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget this :IMAGE_NOT_AVAILABLE) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))))))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (JR/invoke this :jm_startDataWorkers_0)
        (JR/invoke this :jm_processDataWorkerResults_0)))

    
(defn jm_getGenericProfileActions_0 [this]
  (let []
        (JR/fget this :genericProfileActions)))

    
(defn jm_setGenericProfileActions_1 [this p_genericProfileActions]
  (let [ l_genericProfileActions (volatile! p_genericProfileActions)]
        (JR/fset this :genericProfileActions @l_genericProfileActions)))
(JR/signature 'TestInputAutomationCaptureWorker :jm_setGenericProfileActions_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActions;" 'jm_setGenericProfileActions_1)



