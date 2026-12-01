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
;; package org.allbinary.logic.io

(ns FileStreamFactory (:require-macros [JR]))

(JR/register 'FileStreamFactory nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :context nil)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (if (JR/eq (FileStreamFactory/jstatic_SINGLETON) (JR/fget (JR/scall 'NullUtil :jm_getInstance_0) :NULL_OBJECT))
            (do
            (FileStreamFactory/jstatic_set_SINGLETON (FileStreamFactory/jnew_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0)))))
        (FileStreamFactory/jstatic_SINGLETON)))

    
(defn jinit_1 [this p_context]
  (let [ l_context (volatile! p_context)]
    nil (jinitfields this)
        (JR/fset this :context @l_context))
  this)

(defn jnew_1 [p_context ]
  (let [o (JR/alloc 'FileStreamFactory)] (jinit_1 o p_context) o))

    
(defn jm_getFileInputStreamInstance_2 [this p_path p_fileName]
  (let [ l_path (volatile! p_path) l_fileName (volatile! p_fileName)]
        (AbFileInputStream/jnew_1 (JR/invoke (JR/invoke this :jm_getContext_0) :jm_openFileInput_1 @l_fileName))))
(JR/signature 'FileStreamFactory :jm_getFileInputStreamInstance_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getFileInputStreamInstance_2)

    
(defn jm_getFileOutputStreamInstance_2 [this p_path p_fileName]
  (let [ l_path (volatile! p_path) l_fileName (volatile! p_fileName) l_context (volatile! nil)]
        (vreset! l_context (JR/invoke this :jm_getContext_0))
        (JR/invoke @l_context :jm_deleteFile_1 @l_fileName)
        (AbFileOutputStream/jnew_1 (JR/invoke @l_context :jm_openFileOutput_2 @l_fileName 0))))
(JR/signature 'FileStreamFactory :jm_getFileOutputStreamInstance_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getFileOutputStreamInstance_2)

    
(defn jm_delete_2 [this p_path p_fileName]
  (let [ l_path (volatile! p_path) l_fileName (volatile! p_fileName)]
        (JR/invoke (JR/invoke this :jm_getContext_0) :jm_deleteFile_1 @l_fileName)))
(JR/signature 'FileStreamFactory :jm_delete_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_delete_2)

    
(defn jm_getContext_0 [this]
  (let []
        (JR/fget this :context)))



