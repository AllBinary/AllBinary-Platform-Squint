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
;; package org.allbinary.logic.io.file.visitor

(ns IncludeFileExtensionsBooleanFileVisitor (:require-macros [JR]))

(JR/register 'IncludeFileExtensionsBooleanFileVisitor 'BooleanFileVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_1 [this p_filterStringBasicArrayList]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList)]
        (BooleanFileVisitor/jinit_1 this @l_filterStringBasicArrayList) (jinitfields this))
  this)

(defn jnew_1 [p_filterStringBasicArrayList ]
  (let [o (JR/alloc 'IncludeFileExtensionsBooleanFileVisitor)] (jinit_1 o p_filterStringBasicArrayList) o))

    
(defn jm_visit_1 [this p_file]
  (let [ l_file (volatile! p_file)](JR/method
        (if (== (JR/invoke (JR/invoke this :jm_getFilterStringBasicArrayList_0) :jm_size_0) 0)
            (do
            (JR/jreturn false)))
        (JR/invoke-super 'BooleanFileVisitor this :jm_visit_1 @l_file))))
(JR/signature 'IncludeFileExtensionsBooleanFileVisitor :jm_visit_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_visit_1)

    
(defn jm_visit_2 [this p_file p_fileNameString]
  (let [ l_file (volatile! p_file) l_fileNameString (volatile! p_fileNameString) l_fileNameAndExtension (volatile! nil) l_startIndex (volatile! nil) l_fileName (volatile! nil)](JR/method
        (vreset! l_fileNameAndExtension (JR/invoke @l_file :jm_getPath_0))
        (if (> (JR/slength @l_fileNameAndExtension) (JR/slength @l_fileNameString))
            (do
            (vreset! l_startIndex (int (JR/unchecked-subtract (JR/slength @l_fileNameAndExtension) (JR/slength @l_fileNameString))))
            (vreset! l_fileName (JR/invoke @l_fileNameAndExtension :jm_substring_1 @l_startIndex))
            (if (== (JR/invoke @l_fileName :jm_compareTo_1 @l_fileNameString) 0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'IncludeFileExtensionsBooleanFileVisitor :jm_visit_2 "Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;" 'jm_visit_2)



