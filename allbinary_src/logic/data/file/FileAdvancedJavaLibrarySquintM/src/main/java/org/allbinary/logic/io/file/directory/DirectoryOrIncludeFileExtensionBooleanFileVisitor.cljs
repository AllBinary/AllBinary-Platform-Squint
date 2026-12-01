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

(ns DirectoryOrIncludeFileExtensionBooleanFileVisitor (:require-macros [JR]))

(JR/register 'DirectoryOrIncludeFileExtensionBooleanFileVisitor 'IncludeFileExtensionsBooleanFileVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :includesString nil)
  this)

    
(defn jinit_1 [this p_filterStringBasicArrayList]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList)]
        (IncludeFileExtensionsBooleanFileVisitor/jinit_1 this @l_filterStringBasicArrayList) (jinitfields this)
        (JR/fset this :includesString nil))
  this)

(defn jnew_1 [p_filterStringBasicArrayList ]
  (let [o (JR/alloc 'DirectoryOrIncludeFileExtensionBooleanFileVisitor)] (jinit_1 o p_filterStringBasicArrayList) o))

    
(defn jinit_2 [this p_filterStringBasicArrayList p_includesString]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList) l_includesString (volatile! p_includesString)]
        (IncludeFileExtensionsBooleanFileVisitor/jinit_1 this @l_filterStringBasicArrayList) (jinitfields this)
        (JR/fset this :includesString @l_includesString))
  this)

(defn jnew_2 [p_filterStringBasicArrayList p_includesString ]
  (let [o (JR/alloc 'DirectoryOrIncludeFileExtensionBooleanFileVisitor)] (jinit_2 o p_filterStringBasicArrayList p_includesString) o))

    
(defn jm_visit_1 [this p_file]
  (let [ l_file (volatile! p_file)](JR/method
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (JR/jreturn true)))
        (if (or (nil? (JR/fget this :includesString)) (>= (JR/invoke (JR/invoke @l_file :jm_getAbsolutePath_0) :jm_indexOf_1 (JR/fget this :includesString)) 0))
            (do
            (JR/invoke-super 'IncludeFileExtensionsBooleanFileVisitor this :jm_visit_1 @l_file))
            (do
            false)))))
(JR/signature 'DirectoryOrIncludeFileExtensionBooleanFileVisitor :jm_visit_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_visit_1)



