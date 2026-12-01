;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2002 AllBinary 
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
;; package org.allbinary.logic.io.file.directory

(ns DirectoryFileVisitor (:require-macros [JR]))

(JR/register 'DirectoryFileVisitor nil '[VisitorInterface java.io.FileFilter])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'DirectoryFileVisitor)] (jinit_0 o) o))

    
(defn jm_accept_1 [this p_arg0]
  (let [ l_arg0 (volatile! p_arg0)]
        (JR/invoke (JR/invoke this :jm_visit_1 @l_arg0) :jm_booleanValue_0)))
(JR/signature 'DirectoryFileVisitor :jm_accept_1 "Ljava/io/File;" 'jm_accept_1)

    
(defn jm_visit_1 [this p_anyType]
  (let [ l_anyType (volatile! p_anyType) l_file (volatile! nil) l_index (volatile! nil) l_aFile (volatile! nil)](JR/method
        (vreset! l_file @l_anyType)
        (vreset! l_index 1)
        (vreset! l_aFile (JR/invoke @l_file :jm_getParentFile_0))
        (JR/jwhile false false (some? (vreset! l_aFile (JR/invoke @l_aFile :jm_getParentFile_0)))
            (JR/vinc l_index 1 :int false))
        (if (and (JR/invoke @l_file :jm_isDirectory_0) (< @l_index 5))
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'DirectoryFileVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1)



