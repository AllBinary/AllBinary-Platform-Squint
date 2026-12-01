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

(ns Directory (:require-macros [JR]))

(JR/register 'Directory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (Directory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (Directory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'Directory)] (jinit_0 o) o))

    
(defn jm_create_1_oLorg_allbinary_logic_io_path_AbPath_ [this p_directoryAbPath]
  (let [ l_directoryAbPath (volatile! p_directoryAbPath)]
        (JR/invoke this :jm_create_1 (JR/invoke @l_directoryAbPath :jm_toFileSystemString_0))))
(JR/signature 'Directory :jm_create_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_create_1_oLorg_allbinary_logic_io_path_AbPath_)

(declare jm_create_1_oLorg_allbinary_logic_io_path_AbPath_ jm_create_1_oLjava_lang_String_)
(defn jm_create_1 [& jargs]
  (JR/overload "jm_create_1" [["Lorg/allbinary/logic/io/path/AbPath;" jm_create_1_oLorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;" jm_create_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_remove_1_oLorg_allbinary_logic_io_path_AbPath_ [this p_existingDirectoryAbPath]
  (let [ l_existingDirectoryAbPath (volatile! p_existingDirectoryAbPath)]
        (JR/invoke this :jm_remove_1 (JR/invoke @l_existingDirectoryAbPath :jm_toFileSystemString_0))))
(JR/signature 'Directory :jm_remove_1 "Lorg/allbinary/logic/io/path/AbPath;" 'jm_remove_1_oLorg_allbinary_logic_io_path_AbPath_)

(declare jm_remove_1_oLorg_allbinary_logic_io_path_AbPath_ jm_remove_1_oLjava_lang_String_)
(defn jm_remove_1 [& jargs]
  (JR/overload "jm_remove_1" [["Lorg/allbinary/logic/io/path/AbPath;" jm_remove_1_oLorg_allbinary_logic_io_path_AbPath_]["Ljava/lang/String;" jm_remove_1_oLjava_lang_String_]] (rest jargs) jargs))

    
(defn jm_create_1_oLjava_lang_String_ [this p_directory]
  (let [ l_directory (volatile! p_directory) l_directoryFile (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_directoryFile (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_getInstance_1 @l_directory))
            (if (not (JR/invoke @l_directoryFile :jm_isDirectory_0))
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Creating Directories: ") (JR/s @l_directory)) this "create")
                (if (not (JR/invoke @l_directoryFile :jm_mkdirs_0))
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/scall 'PreLogUtil :jm_putOE_4 (str (JR/s "Error Creating Directories: ") (JR/s @l_directory)) this "create" @l_e)
            (JR/jreturn false)) :else (throw jt))))))))
(JR/signature 'Directory :jm_create_1 "Ljava/lang/String;" 'jm_create_1_oLjava_lang_String_)

    
(defn jm_remove_1_oLjava_lang_String_ [this p_existingDirectory]
  (let [ l_existingDirectory (volatile! p_existingDirectory) l_existingDirectoryFile (volatile! nil)]
        (vreset! l_existingDirectoryFile (JR/invoke (JR/scall 'FileFactory :jm_getInstance_0) :jm_getInstance_1 @l_existingDirectory))
        (if (JR/invoke @l_existingDirectoryFile :jm_isDirectory_0)
            (do
            (if (> (JR/alen (JR/invoke @l_existingDirectoryFile :jm_list_0)) 0)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s (str (JR/s "Did not remove category: ") (JR/s @l_existingDirectory))) (JR/s " because files exist")))))
                (if (JR/invoke @l_existingDirectoryFile :jm_delete_0)
                (do
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s "Successfully Removed: ") (JR/s @l_existingDirectory)) "Directory" "remove")))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Category Directory Is Missing:") (JR/s @l_existingDirectory))))))))
(JR/signature 'Directory :jm_remove_1 "Ljava/lang/String;" 'jm_remove_1_oLjava_lang_String_)

    
(defn jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_ [this p_fileFilter p_file]
  (let [ l_fileFilter (volatile! p_fileFilter) l_file (volatile! p_file)]
        (JR/invoke this :jm_search_3 @l_fileFilter @l_file false)))
(JR/signature 'Directory :jm_search_2 "Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_)

(declare jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_ jm_search_2_oLorg_allbinary_logic_io_file_AbFile_Z jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_ jm_search_2_oILorg_allbinary_logic_io_file_AbFile_)
(defn jm_search_2 [& jargs]
  (JR/overload "jm_search_2" [["Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;" jm_search_2_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_]["Lorg/allbinary/logic/io/file/AbFile;Z" jm_search_2_oLorg_allbinary_logic_io_file_AbFile_Z]["Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;" jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_]["ILorg/allbinary/logic/io/file/AbFile;" jm_search_2_oILorg_allbinary_logic_io_file_AbFile_]] (rest jargs) jargs))

    
(defn jm_search_3_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_Z [this p_fileFilter p_file p_isRecursiveSearch]
  (let [ l_fileFilter (volatile! p_fileFilter) l_file (volatile! p_file) l_isRecursiveSearch (volatile! p_isRecursiveSearch) l_fileList (volatile! nil) l_recursiveFileList (volatile! nil) l_fileArray (volatile! nil) l_files (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_fileList (BasicArrayListD/jnew_0))
        (vreset! l_recursiveFileList nil)
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (vreset! l_fileArray (JR/invoke @l_file :jm_listFilesFileFilter_1 @l_fileFilter))
            (if (nil? @l_fileArray)
                (do
                (JR/jreturn @l_fileList)))
            (vreset! l_files (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 @l_fileArray))
            (if (nil? @l_files)
                (do
                (JR/jreturn @l_fileList)))
            (vreset! l_size (JR/alen @l_files))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_fileList :jm_add_1 (JR/aget* @l_files @l_index))
                (if @l_isRecursiveSearch
                    (do
                    (vreset! l_recursiveFileList (JR/invoke this :jm_search_3 @l_fileFilter (JR/aget* @l_files @l_index) @l_isRecursiveSearch))
                    (JR/invoke @l_fileList :jm_addAllList_1 @l_recursiveFileList)))))))
        @l_fileList)))
(JR/signature 'Directory :jm_search_3 "Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;Z" 'jm_search_3_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_Z)

(declare jm_search_3_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_Z jm_search_3_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_Z jm_search_3_oILorg_allbinary_logic_io_file_AbFile_Z)
(defn jm_search_3 [& jargs]
  (JR/overload "jm_search_3" [["Ljava/io/FileFilter;Lorg/allbinary/logic/io/file/AbFile;Z" jm_search_3_oLjava_io_FileFilter_Lorg_allbinary_logic_io_file_AbFile_Z]["Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;Z" jm_search_3_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_Z]["ILorg/allbinary/logic/io/file/AbFile;Z" jm_search_3_oILorg_allbinary_logic_io_file_AbFile_Z]] (rest jargs) jargs))

    
(defn jm_search_1 [this p_file]
  (let [ l_file (volatile! p_file)]
        (JR/invoke this :jm_search_2 @l_file false)))
(JR/signature 'Directory :jm_search_1 "Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_1)

    
(defn jm_search_2_oLorg_allbinary_logic_io_file_AbFile_Z [this p_file p_isRecursiveSearch]
  (let [ l_file (volatile! p_file) l_isRecursiveSearch (volatile! p_isRecursiveSearch) l_fileList (volatile! nil) l_recursiveFileList (volatile! nil) l_fileArray (volatile! nil) l_files (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_fileList (BasicArrayListD/jnew_0))
        (vreset! l_recursiveFileList nil)
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (vreset! l_fileArray (JR/invoke @l_file :jm_listFiles_0))
            (if (nil? @l_fileArray)
                (do
                (JR/jreturn @l_fileList)))
            (vreset! l_files (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 @l_fileArray))
            (if (nil? @l_files)
                (do
                (JR/jreturn @l_fileList)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_files)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_fileList :jm_add_1 (JR/aget* @l_files @l_index))
                (if @l_isRecursiveSearch
                    (do
                    (vreset! l_recursiveFileList (JR/invoke this :jm_search_2 (JR/aget* @l_files @l_index) @l_isRecursiveSearch))
                    (JR/invoke @l_fileList :jm_addAllList_1 @l_recursiveFileList)))))))
        @l_fileList)))
(JR/signature 'Directory :jm_search_2 "Lorg/allbinary/logic/io/file/AbFile;Z" 'jm_search_2_oLorg_allbinary_logic_io_file_AbFile_Z)

    
(defn jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_ [this p_searchValue p_file]
  (let [ l_searchValue (volatile! p_searchValue) l_file (volatile! p_file)]
        (JR/invoke this :jm_search_3 @l_searchValue @l_file false)))
(JR/signature 'Directory :jm_search_2 "Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_search_3_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_Z [this p_searchValue p_file p_isRecursiveSearch]
  (let [ l_searchValue (volatile! p_searchValue) l_file (volatile! p_file) l_isRecursiveSearch (volatile! p_isRecursiveSearch) l_fileList (volatile! nil) l_recursiveFileList (volatile! nil) l_fileArray (volatile! nil) l_files (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_fileList (BasicArrayListD/jnew_0))
        (vreset! l_recursiveFileList nil)
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (vreset! l_fileArray (JR/invoke @l_file :jm_listFiles_0))
            (if (nil? @l_fileArray)
                (do
                (JR/jreturn @l_fileList)))
            (vreset! l_files (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 @l_fileArray))
            (if (nil? @l_files)
                (do
                (JR/jreturn @l_fileList)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_files)) (do (JR/vinc l_index 1 :int false))
                (if (>= (JR/invoke (JR/invoke (JR/aget* @l_files @l_index) :jm_getPath_0) :jm_indexOf_1 @l_searchValue) 0)
                    (do
                    (JR/invoke @l_fileList :jm_add_1 (JR/aget* @l_files @l_index))))
                (if @l_isRecursiveSearch
                    (do
                    (vreset! l_recursiveFileList (JR/invoke this :jm_search_3 @l_searchValue (JR/aget* @l_files @l_index) @l_isRecursiveSearch))
                    (JR/invoke @l_fileList :jm_addAllList_1 @l_recursiveFileList)))))))
        @l_fileList)))
(JR/signature 'Directory :jm_search_3 "Ljava/lang/String;Lorg/allbinary/logic/io/file/AbFile;Z" 'jm_search_3_oLjava_lang_String_Lorg_allbinary_logic_io_file_AbFile_Z)

    
(defn jm_search_2_oILorg_allbinary_logic_io_file_AbFile_ [this p_level p_file]
  (let [ l_level (volatile! p_level) l_file (volatile! p_file)]
        (JR/invoke this :jm_search_3 @l_level @l_file false)))
(JR/signature 'Directory :jm_search_2 "ILorg/allbinary/logic/io/file/AbFile;" 'jm_search_2_oILorg_allbinary_logic_io_file_AbFile_)

    
(defn jm_search_3_oILorg_allbinary_logic_io_file_AbFile_Z [this p_level p_file p_isRecursiveSearch]
  (let [ l_level (volatile! p_level) l_file (volatile! p_file) l_isRecursiveSearch (volatile! p_isRecursiveSearch) l_fileList (volatile! nil) l_recursiveFileList (volatile! nil) l_fileArray (volatile! nil) l_files (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_fileList (BasicArrayListD/jnew_0))
        (vreset! l_recursiveFileList nil)
        (if (JR/invoke @l_file :jm_isDirectory_0)
            (do
            (vreset! l_fileArray (JR/invoke @l_file :jm_listFiles_0))
            (if (nil? @l_fileArray)
                (do
                (JR/jreturn @l_fileList)))
            (vreset! l_files (JR/scall 'FileWrapperUtil :jm_wrapFiles_1 @l_fileArray))
            (if (nil? @l_files)
                (do
                (JR/jreturn @l_fileList)))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_files)) (do (JR/vinc l_index 1 :int false))
                (JR/invoke @l_fileList :jm_add_1 (JR/aget* @l_files @l_index))
                (if (<= @l_level 0)
                    (do
                    (JR/jreturn @l_fileList)))
                (vreset! l_recursiveFileList (JR/invoke this :jm_search_3 (int (JR/unchecked-subtract @l_level 1)) (JR/aget* @l_files @l_index) @l_isRecursiveSearch))
                (JR/invoke @l_fileList :jm_addAllList_1 @l_recursiveFileList)))))
        @l_fileList)))
(JR/signature 'Directory :jm_search_3 "ILorg/allbinary/logic/io/file/AbFile;Z" 'jm_search_3_oILorg_allbinary_logic_io_file_AbFile_Z)



