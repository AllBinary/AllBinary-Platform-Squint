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

(ns ImageActionScriptOutputProcessor (:require-macros [JR]))

(JR/register 'ImageActionScriptOutputProcessor nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'ImageActionScriptOutputProcessor)] (jinit_0 o) o))

    
(defn jm_process_2 [p_imageActionScriptOutputInterface p_frame]
  (let [this nil l_imageActionScriptOutputInterface (volatile! p_imageActionScriptOutputInterface) l_frame (volatile! p_frame) l_logUtil (volatile! nil) l_commonStrings (volatile! nil) l_imageTypes (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_imageType (volatile! nil) l_imageIOInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s "Start - Processing at: ") (JR/s (JR/to-string-of @l_imageActionScriptOutputInterface))) "ImageActionScriptOutputProcessor" (JR/fget @l_commonStrings :PROCESS))
        (vreset! l_imageTypes (JR/invoke @l_imageActionScriptOutputInterface :jm_getImageTypes_0))
        (vreset! l_vector (JR/invoke @l_imageTypes :jm_getVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_imageType (JR/invoke @l_vector :jm_get_1 @l_index))
            (vreset! l_imageIOInterface (JR/scall 'InputImageIOInterfaceFactory :jm_getInstance_1 @l_imageType))
            (JR/invoke @l_imageIOInterface :jm_save_1 @l_frame)))))



