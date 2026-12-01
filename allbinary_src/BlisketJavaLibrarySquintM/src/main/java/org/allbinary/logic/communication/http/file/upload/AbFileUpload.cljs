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

(ns AbFileUpload (:require-macros [JR]))

(JR/register 'AbFileUpload 'FileUpload '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_fileItemFactory]
  (let [ l_fileItemFactory (volatile! p_fileItemFactory)]
        (FileUpload/jinit_1 this @l_fileItemFactory) (jinitfields this))
  this)

(defn jnew_1 [p_fileItemFactory ]
  (let [o (JR/alloc 'AbFileUpload)] (jinit_1 o p_fileItemFactory) o))

    
(defn jm_getItemIterator_1 [this p_request]
  (let [ l_request (volatile! p_request)]
        (JR/invoke-super 'FileUpload this :jm_getItemIterator_1 (ServletRequestContext/jnew_1 @l_request))))
(JR/signature 'AbFileUpload :jm_getItemIterator_1 "Ljavax/servlet/http/HttpServletRequest;" 'jm_getItemIterator_1)



