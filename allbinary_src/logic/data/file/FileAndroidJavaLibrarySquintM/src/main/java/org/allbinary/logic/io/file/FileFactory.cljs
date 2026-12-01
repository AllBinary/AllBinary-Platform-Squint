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
;; package org.allbinary.logic.io.file

(ns FileFactory (:require-macros [JR]))

(JR/register 'FileFactory nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (FileFactory/jnew_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :context nil)
  this)

    
(defn jinit_1 [this p_context]
  (let [ l_context (volatile! p_context)]
    nil (jinitfields this)
        (JR/fset this :context @l_context))
  this)

(defn jnew_1 [p_context ]
  (let [o (JR/alloc 'FileFactory)] (jinit_1 o p_context) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileFactory/jstatic_SINGLETON)))

    
(defn jm_isFile_1 [this p_path]
  (let [ l_path (volatile! p_path) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :context) :jm_openFileInput_1 @l_path)
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.FileNotFoundException) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'FileFactory :jm_isFile_1 "Ljava/lang/String;" 'jm_isFile_1)

    
(defn jm_getContext_0 [this]
  (let []
        (JR/fget this :context)))

    
(defn jm_getFile_1 [this p_filePath]
  (let [ l_filePath (volatile! p_filePath)]
        (JR/scall 'AbFile :jm_createAbFileFromRawPath_1 @l_filePath)))
(JR/signature 'FileFactory :jm_getFile_1 "Ljava/lang/String;" 'jm_getFile_1)

    
(defn jm_getInstance_2 [this p_file p_childFilePath]
  (let [ l_file (volatile! p_file) l_childFilePath (volatile! p_childFilePath)]
        (JR/scall 'AbFile :jm_createAbFileWithChild_2 @l_file @l_childFilePath)))
(JR/signature 'FileFactory :jm_getInstance_2 "Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;" 'jm_getInstance_2)



