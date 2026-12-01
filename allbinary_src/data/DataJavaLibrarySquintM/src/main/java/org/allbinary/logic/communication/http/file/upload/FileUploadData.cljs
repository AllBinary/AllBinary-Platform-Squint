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

(ns FileUploadData (:require-macros [JR]))

(JR/register 'FileUploadData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileUploadData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :FILE nil)
  (JR/fdefault this :UPLOAD_TO_FILE_PATH nil)
  (JR/fdefault this :FILE_DATA nil)
    (JR/fset this :FILE "download_file_permissions.xml")
    (JR/fset this :UPLOAD_TO_FILE_PATH "FILE_UPLOAD_UPLOAD_TO_FILE_PATH")
    (JR/fset this :FILE_DATA "FILE_UPLOAD_FILE_DATA")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'FileUploadData)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileUploadData/jstatic_instance)))



