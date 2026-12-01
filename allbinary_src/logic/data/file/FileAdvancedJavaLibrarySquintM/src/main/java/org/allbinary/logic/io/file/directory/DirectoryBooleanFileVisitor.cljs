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
;; package org.allbinary.logic.io.file.directory

(ns DirectoryBooleanFileVisitor (:require-macros [JR]))

(JR/register 'DirectoryBooleanFileVisitor nil '[VisitorInterface])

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
  (let [o (JR/alloc 'DirectoryBooleanFileVisitor)] (jinit_0 o) o))

    
(defn jm_visit_1_oLjava_lang_Object_ [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke this :jm_visit_1 @l_anyType)))
(JR/signature 'DirectoryBooleanFileVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1_oLjava_lang_Object_)

(declare jm_visit_1_oLjava_lang_Object_ jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_)
(defn jm_visit_1 [& jargs]
  (JR/overload "jm_visit_1" [["Ljava/lang/Object;" jm_visit_1_oLjava_lang_Object_]["Lorg/allbinary/logic/io/file/AbFile;" jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_ [this p_file]
  (let [ l_file (volatile! p_file)](JR/method
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (JR/jreturn true)))
        false)))
(JR/signature 'DirectoryBooleanFileVisitor :jm_visit_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_)



