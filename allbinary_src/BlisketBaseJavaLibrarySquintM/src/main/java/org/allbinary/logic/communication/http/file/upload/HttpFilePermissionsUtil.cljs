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
;; package org.allbinary.logic.communication.http.file.upload

(ns HttpFilePermissionsUtil (:require-macros [JR]))

(JR/register 'HttpFilePermissionsUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HttpFilePermissionsUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'HttpFilePermissionsUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HttpFilePermissionsUtil/jstatic_instance)))

    
(defn jm_create_1 [this p_path]
  (let [ l_path (volatile! p_path) l_file (volatile! nil)]
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 @l_path))
        (if (not (JR/invoke @l_file :jm_isFile_0))
            (do
            (JR/invoke @l_file :jm_createNewFile_0)))))
(JR/signature 'HttpFilePermissionsUtil :jm_create_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_create_1)



