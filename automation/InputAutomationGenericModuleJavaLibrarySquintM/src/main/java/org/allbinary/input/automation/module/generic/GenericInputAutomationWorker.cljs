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
;; package org.allbinary.input.automation.module.generic

(ns GenericInputAutomationWorker (:require-macros [JR]))

(JR/register 'GenericInputAutomationWorker 'AbstractInputAutomationWorker '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :PROCESS_DATA_WORKER_RESULTS nil)
  (JR/fdefault this :lastFrame nil)
  (JR/fdefault this :frame nil)
  (JR/fdefault this :genericProfile nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :PROCESS_DATA_WORKER_RESULTS "processDataWorkerResults")
    (JR/fset this :lastFrame (long (int (JR/unchecked-negate (JR/c2i 1)))))
  this)

    
(defn jinit_4 [this p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface]
  (let [ l_inputAutomationActionInterface (volatile! p_inputAutomationActionInterface) l_genericProfile (volatile! p_genericProfile) l_motionRectangleConstraintsInterface (volatile! p_motionRectangleConstraintsInterface) l_imageComparatorConstraintsInterface (volatile! p_imageComparatorConstraintsInterface) l_vector (volatile! nil) l_size (volatile! nil) l_genericProfileDataWorkerType (volatile! nil) l_index (volatile! nil)]
        (AbstractInputAutomationWorker/jinit_1 this @l_inputAutomationActionInterface) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_setCaptureWorker_1 (JR/scall 'GenericProfileCaptureWorkerFactory :jm_getInstance_1 @l_genericProfile))
        (JR/invoke this :jm_setInputAutomationActionInterface_1 @l_inputAutomationActionInterface)
        (JR/invoke this :jm_setImageComparisonWorker_1 (ImageComparisonWorker/jnew_1 @l_imageComparatorConstraintsInterface))
        (JR/invoke this :jm_setMotionRectanglesWorker_1 (MotionRectanglesWorker/jnew_1 @l_motionRectangleConstraintsInterface))
        (JR/invoke this :jm_setGenericProfile_1 @l_genericProfile)
        (vreset! l_vector (JR/invoke (JR/invoke this :jm_getGenericProfile_0) :jm_getGenericProfileDataWorkerTypeVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_genericProfileDataWorkerType (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Adding Listener: ") (JR/s @l_genericProfileDataWorkerType)) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
            (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "COMPARISON"))
                (do
                (JR/invoke (JR/invoke this :jm_getCaptureWorker_0) :jm_addListenerInterface_1 (JR/invoke this :jm_getImageComparisonWorker_0)))
                (if (JR/eq @l_genericProfileDataWorkerType (JR/sget 'GenericProfileDataWorkerType "MOTION"))
                (do
                (JR/invoke (JR/invoke this :jm_getImageComparisonWorker_0) :jm_addListenerInterface_1 (JR/invoke this :jm_getMotionRectanglesWorker_0))))))))
  this)

(defn jnew_4 [p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface ]
  (let [o (JR/alloc 'GenericInputAutomationWorker)] (jinit_4 o p_inputAutomationActionInterface p_genericProfile p_motionRectangleConstraintsInterface p_imageComparatorConstraintsInterface) o))

    
(defn jm_processDataWorkerResults_0 [this]
  (let [ l_cacheInterface (volatile! nil) l_keyArray (volatile! nil) l_hashMap (volatile! nil) l_set (volatile! nil) l_actionNameArray (volatile! nil) l_size (volatile! nil) l_actionNameString (volatile! nil) l_genericProfileAction (volatile! nil) l_genericProfileActionScript (volatile! nil) l_vector (volatile! nil) l_index (volatile! nil)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
        (JR/invoke this :jm_waitForDataWorkers_0)
        (vreset! l_cacheInterface (JR/scall 'CapturedBufferedImagesCacheSingleton :jm_getInstance_0))
        (vreset! l_keyArray (JR/invoke (JR/invoke @l_cacheInterface :jm_keySet_0) :jm_toArray_0))
        (if (> (JR/alen @l_keyArray) 0)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Image Available" this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
            (JR/invoke this :jm_setFrame_1 (JR/aget* @l_keyArray (int (JR/unchecked-subtract (JR/alen @l_keyArray) 1))))
            (if (> (JR/invoke this :jm_getFrame_0) (JR/fget this :lastFrame))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Processing new frame: ") (JR/s (JR/invoke this :jm_getFrame_0))) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
                (vreset! l_hashMap (JR/invoke (JR/invoke (JR/invoke this :jm_getGenericProfile_0) :jm_getGenericProfileActions_0) :jm_getHashMap_0))
                (vreset! l_set (JR/invoke @l_hashMap :jm_keySet_0))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s "Processing ") (JR/s (JR/invoke @l_set :jm_size_0)))) (JR/s "Actions")) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
                (vreset! l_actionNameArray (JR/invoke @l_set :jm_toArray_0))
                (vreset! l_size (JR/alen @l_actionNameArray))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_actionNameString (JR/aget* @l_actionNameArray @l_index))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Processing Action: ") (JR/s @l_actionNameString)) this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))
                    (vreset! l_genericProfileAction (JR/invoke @l_hashMap :jm_get_1 @l_actionNameString))
                    (vreset! l_genericProfileActionScript (JR/invoke @l_genericProfileAction :jm_getGenericProfileActionScript_0))
                    (vreset! l_vector (JR/invoke @l_genericProfileActionScript :jm_getProfileActionConditionInterfaceVector_0))
                    (JR/scall 'CaptureWorkerUtil :jm_processProfileActionConditions_2 @l_vector (JR/invoke this :jm_getFrame_0))))
                (JR/fset this :lastFrame (JR/invoke this :jm_getFrame_0)))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Image Not Available" this (JR/fget this :PROCESS_DATA_WORKER_RESULTS))))))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :PROCESS))
        (JR/invoke this :jm_startDataWorkers_0)
        (JR/invoke this :jm_processDataWorkerResults_0)))

    
(defn jm_getGenericProfile_0 [this]
  (let []
        (JR/fget this :genericProfile)))

    
(defn jm_setGenericProfile_1 [this p_genericProfile]
  (let [ l_genericProfile (volatile! p_genericProfile)]
        (JR/fset this :genericProfile @l_genericProfile)))
(JR/signature 'GenericInputAutomationWorker :jm_setGenericProfile_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/GenericProfile;" 'jm_setGenericProfile_1)

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))

    
(defn jm_setFrame_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
        (JR/fset this :frame @l_frame)))
(JR/signature 'GenericInputAutomationWorker :jm_setFrame_1 "Ljava/lang/Long;" 'jm_setFrame_1)



