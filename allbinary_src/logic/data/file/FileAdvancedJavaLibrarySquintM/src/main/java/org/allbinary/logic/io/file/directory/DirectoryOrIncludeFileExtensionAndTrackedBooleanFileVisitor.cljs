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

(ns DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor (:require-macros [JR]))

(JR/register 'DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor 'IncludeFileExtensionsBooleanFileVisitor '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :trackedStrings nil)
  (JR/fdefault this :gitProcessHelper nil)
  (JR/fdefault this :includesString nil)
    (JR/fset this :trackedStrings (JR/scall 'TrackedStrings :jm_getInstance_0))
    (JR/fset this :gitProcessHelper (JR/scall 'GitProcessHelper :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_filterStringBasicArrayList]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList)]
        (IncludeFileExtensionsBooleanFileVisitor/jinit_1 this @l_filterStringBasicArrayList) (jinitfields this)
        (JR/fset this :includesString nil))
  this)

(defn jnew_1 [p_filterStringBasicArrayList ]
  (let [o (JR/alloc 'DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor)] (jinit_1 o p_filterStringBasicArrayList) o))

    
(defn jinit_2 [this p_filterStringBasicArrayList p_includesString]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList) l_includesString (volatile! p_includesString)]
        (IncludeFileExtensionsBooleanFileVisitor/jinit_1 this @l_filterStringBasicArrayList) (jinitfields this)
        (JR/fset this :includesString @l_includesString))
  this)

(defn jnew_2 [p_filterStringBasicArrayList p_includesString ]
  (let [o (JR/alloc 'DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor)] (jinit_2 o p_filterStringBasicArrayList p_includesString) o))

    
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
(JR/signature 'DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor :jm_visit_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_visit_1)

    
(defn jm_visit_2 [this p_file p_fileNameString]
  (let [ l_file (volatile! p_file) l_fileNameString (volatile! p_fileNameString) l_filePath (volatile! nil)](JR/method
        (vreset! l_filePath (JR/invoke @l_file :jm_getPath_0))
        (if (JR/invoke-super 'IncludeFileExtensionsBooleanFileVisitor this :jm_visit_2 @l_file @l_fileNameString)
            (do
            (if (not (or (or (JR/invoke @l_filePath :jm_contains_1 (JR/fget (JR/fget this :trackedStrings) :APPLICATION)) (JR/invoke @l_filePath :jm_contains_1 (JR/fget (JR/fget this :trackedStrings) :APP))) (JR/invoke @l_filePath :jm_contains_1 (JR/fget (JR/fget this :trackedStrings) :HTML_TEMP))))
                (do
                (if (not (or (JR/invoke @l_filePath :jm_contains_1 (JR/fget (JR/fget this :trackedStrings) :TARGET_PATH_WINDOWS)) (JR/invoke @l_filePath :jm_contains_1 (JR/fget (JR/fget this :trackedStrings) :TARGET_PATH_UNIX))))
                    (do
                    (if (JR/invoke (JR/fget this :gitProcessHelper) :jm_isTracked_1 @l_file)
                        (do
                        (JR/jreturn true))
                        (do
                        nil)))
                    (do
                    nil)))
                (do
                nil))))
        false)))
(JR/signature 'DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor :jm_visit_2 "Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;" 'jm_visit_2)

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args) l_commonFileStrings (volatile! nil) l_list (volatile! nil) l_filePath (volatile! nil) l_result (volatile! nil)]
        (vreset! l_commonFileStrings (JR/scall 'CommonDataFileStrings :jm_getInstance_0))
        (vreset! l_list (BasicArrayListD/jnew_0))
        (JR/invoke @l_list :jm_add_1 (JR/fget @l_commonFileStrings :JAVA))
        (vreset! l_filePath "G:\\mnt\\bc\\mydev\\games\\ZeptoRacer\\platform\\j2se\\ZeptoRacerStaticPathsJ2SEM\\target\\dependency\\org\\allbinary\\logic\\system\\security\\licensing\\ZeptoRacerPCClientInformation.java")
        (vreset! l_result (JR/invoke (DirectoryOrIncludeFileExtensionAndTrackedBooleanFileVisitor/jnew_1 @l_list) :jm_visit_1 (JR/scall 'AbFile :jm_createAbFileFromRawPath_1 @l_filePath)))
        (JR/println* (str (JR/s (str (JR/s @l_filePath) (JR/s " is Tracked: "))) (JR/s @l_result)))))



