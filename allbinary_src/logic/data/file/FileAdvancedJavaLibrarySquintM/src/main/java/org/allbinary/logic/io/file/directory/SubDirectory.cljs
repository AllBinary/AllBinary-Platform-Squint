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

(ns SubDirectory (:require-macros [JR]))

(JR/register 'SubDirectory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (SubDirectory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :directory nil)
    (JR/fset this :directory (JR/scall 'Directory :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (SubDirectory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SubDirectory)] (jinit_0 o) o))

    
(defn jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_ [this p_fileFilter p_file]
  (let [ l_fileFilter (volatile! p_fileFilter) l_file (volatile! p_file)]
        (JR/invoke (JR/fget this :directory) :jm_search_3 @l_fileFilter @l_file true)))
(JR/signature 'SubDirectory :jm_search_2 "Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_)

(declare jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_ jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_ jm_search_2_oILorg_allbinary_logic_io_file_AbFile_)
(defn jm_search_2 [& jargs]
  (JR/overload "jm_search_2" [["Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;" jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_]["Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;" jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_]["ILorg/allbinary/logic/io/file/AbFile;" jm_search_2_oILorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_search_1 [this p_file]
  (let [ l_file (volatile! p_file)]
        (JR/invoke (JR/fget this :directory) :jm_search_2 @l_file true)))
(JR/signature 'SubDirectory :jm_search_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_1)

    
(defn jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_ [this p_searchValue p_file]
  (let [ l_searchValue (volatile! p_searchValue) l_file (volatile! p_file)]
        (JR/invoke (JR/fget this :directory) :jm_search_3 @l_searchValue @l_file true)))
(JR/signature 'SubDirectory :jm_search_2 "Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_search_2_oILorg_allbinary_logic_io_file_AbFile_ [this p_level p_file]
  (let [ l_level (volatile! p_level) l_file (volatile! p_file)]
        (JR/invoke (JR/fget this :directory) :jm_search_3 @l_level @l_file true)))
(JR/signature 'SubDirectory :jm_search_2 "ILorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oILorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_toString_1 [p_files]
  (let [this nil l_files (volatile! p_files) l_stringBuffer (volatile! nil) l_NEW_LINE (volatile! nil) l_size (volatile! nil) l_file (volatile! nil) l_index (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_NEW_LINE (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :NEW_LINE))
        (vreset! l_size (JR/invoke @l_files :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_file (JR/invoke @l_files :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_file :jm_getPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 @l_NEW_LINE)))
        (JR/to-string-of @l_stringBuffer)))



