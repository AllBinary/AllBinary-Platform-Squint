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

(ns BooleanFileVisitor (:require-macros [JR]))

(JR/register 'BooleanFileVisitor nil '[VisitorInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :filterStringBasicArrayList nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_filterStringBasicArrayList]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList)]
    nil (jinitfields this)
        (JR/invoke this :jm_setFilterStringBasicArrayList_1 @l_filterStringBasicArrayList)
        (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Filter BasicArrayList: ") (JR/s (JR/to-string-of (JR/invoke this :jm_getFilterStringBasicArrayList_0)))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))
  this)

(defn jnew_1 [p_filterStringBasicArrayList ]
  (let [o (JR/alloc 'BooleanFileVisitor)] (jinit_1 o p_filterStringBasicArrayList) o))

    
(defn jm_visit_1_oLjava_lang_Object_ [this p_anyType]
  (let [ l_anyType (volatile! p_anyType)]
        (JR/invoke this :jm_visit_1 @l_anyType)))
(JR/signature 'BooleanFileVisitor :jm_visit_1 "Ljava/lang/Object;" 'jm_visit_1_oLjava_lang_Object_)

(declare jm_visit_1_oLjava_lang_Object_ jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_)
(defn jm_visit_1 [& jargs]
  (JR/overload "jm_visit_1" [["Ljava/lang/Object;" jm_visit_1_oLjava_lang_Object_]["Lorg/allbinary/logic/io/file/AbFile;" jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_ [this p_file]
  (let [ l_file (volatile! p_file) l_list (volatile! nil) l_size (volatile! nil) l_nextFileFilterString (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_list (JR/invoke this :jm_getFilterStringBasicArrayList_0))
        (vreset! l_size (JR/invoke @l_list :jm_size_0))
        (vreset! l_nextFileFilterString nil)
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_nextFileFilterString (JR/invoke @l_list :jm_get_1 @l_index))
            (if (JR/invoke (JR/invoke this :jm_visit_2 @l_file @l_nextFileFilterString) :jm_booleanValue_0)
                (do
                (JR/jreturn true)))))
        false)))
(JR/signature 'BooleanFileVisitor :jm_visit_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_visit_1_oLorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_getFilterStringBasicArrayList_0 [this]
  (let []
        (JR/fget this :filterStringBasicArrayList)))

    
(defn jm_setFilterStringBasicArrayList_1 [this p_filterStringBasicArrayList]
  (let [ l_filterStringBasicArrayList (volatile! p_filterStringBasicArrayList)]
        (JR/fset this :filterStringBasicArrayList @l_filterStringBasicArrayList)))
(JR/signature 'BooleanFileVisitor :jm_setFilterStringBasicArrayList_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setFilterStringBasicArrayList_1)

    
(defn jm_visit_2 [this p_file p_fileNameString]
  (let [ l_file (volatile! p_file) l_fileNameString (volatile! p_fileNameString)]
        false))
(JR/signature 'BooleanFileVisitor :jm_visit_2 "Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;" 'jm_visit_2)



