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
;; package org.allbinary.input.automation.log

(ns FrameLog (:require-macros [JR]))

(JR/register 'FrameLog nil '[])

(def jsv_frameBytes (atom nil))
(def jsv_info (atom nil))
(def jsv_actions (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_frameBytes [] (JR/ensure-init jclinit-state jclinit) @jsv_frameBytes)
(defn jstatic_set_frameBytes [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_frameBytes v))
(defn jstatic_info [] (JR/ensure-init jclinit-state jclinit) @jsv_info)
(defn jstatic_set_info [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_info v))
(defn jstatic_actions [] (JR/ensure-init jclinit-state jclinit) @jsv_actions)
(defn jstatic_set_actions [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_actions v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_frameBytes (JR/invoke (JR/new-string "Frame: ") :jm_getBytes_0))
    (reset! jsv_info (JR/invoke (JR/new-string "Info: \n") :jm_getBytes_0))
    (reset! jsv_actions (JR/invoke (JR/new-string "Actions: \n") :jm_getBytes_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :frame nil)
  (JR/fdefault this :infoStringBuffer nil)
  (JR/fdefault this :actionsStringBuffer nil)
    (JR/fset this :infoStringBuffer (StringMaker/jnew_0))
    (JR/fset this :actionsStringBuffer (StringMaker/jnew_0))
  this)

    
(defn jinit_1 [this p_frame]
  (let [ l_frame (volatile! p_frame)]
    nil (jinitfields this)
        (JR/fset this :frame @l_frame))
  this)

(defn jnew_1 [p_frame ]
  (let [o (JR/alloc 'FrameLog)] (jinit_1 o p_frame) o))

    
(defn jm_addInfo_1 [this p_infoString]
  (let [ l_infoString (volatile! p_infoString)]
        (JR/invoke (JR/fget this :infoStringBuffer) :jm_append_1 @l_infoString)))
(JR/signature 'FrameLog :jm_addInfo_1 "Ljava/lang/String;" 'jm_addInfo_1)

    
(defn jm_addActions_1 [this p_vectorOfStrings]
  (let [ l_vectorOfStrings (volatile! p_vectorOfStrings) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_size (JR/invoke @l_vectorOfStrings :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (JR/invoke this :jm_addAction_1 (JR/invoke @l_vectorOfStrings :jm_get_1 @l_index))))))
(JR/signature 'FrameLog :jm_addActions_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_addActions_1)

    
(defn jm_addAction_1 [this p_action]
  (let [ l_action (volatile! p_action)]
        (JR/invoke (JR/fget this :actionsStringBuffer) :jm_append_1 @l_action)
        (JR/invoke (JR/fget this :actionsStringBuffer) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))))
(JR/signature 'FrameLog :jm_addAction_1 "Ljava/lang/String;" 'jm_addAction_1)

    
(defn jm_write_0 [this]
  (let [ l_filePathStringBuffer (volatile! nil) l_filePath (volatile! nil) l_fileOutputStream (volatile! nil)]
        (vreset! l_filePathStringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/sget 'ImageOutputData "SAVE_PATH"))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 (JR/scall 'LongUtil :jm_fillIn_1 (JR/to-string-of (JR/fget this :frame))))
        (JR/invoke @l_filePathStringBuffer :jm_append_1 ".txt")
        (vreset! l_filePath (JR/to-string-of @l_filePathStringBuffer))
        (vreset! l_fileOutputStream (JR/jvm-new java.io.FileOutputStream (JR/jvm-new java.io.File @l_filePath)))
        (JR/invoke @l_fileOutputStream :jm_write_1 (FrameLog/jstatic_frameBytes))
        (JR/invoke @l_fileOutputStream :jm_write_1 (JR/invoke (JR/to-string-of (JR/invoke this :jm_getFrame_0)) :jm_getBytes_0))
        (JR/invoke @l_fileOutputStream :jm_write_1 \newline)
        (JR/invoke @l_fileOutputStream :jm_write_1 (FrameLog/jstatic_info))
        (JR/invoke @l_fileOutputStream :jm_write_1 (JR/invoke (JR/to-string-of (JR/fget this :infoStringBuffer)) :jm_getBytes_0))
        (JR/invoke @l_fileOutputStream :jm_write_1 \newline)
        (JR/invoke @l_fileOutputStream :jm_write_1 (FrameLog/jstatic_actions))
        (JR/invoke @l_fileOutputStream :jm_write_1 (JR/invoke (JR/to-string-of (JR/fget this :actionsStringBuffer)) :jm_getBytes_0))
        (JR/invoke @l_fileOutputStream :jm_close_0)))

    
(defn jm_getFrame_0 [this]
  (let []
        (JR/fget this :frame)))



