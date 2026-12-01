;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.media

;;import com.sun.imageio.plugins.common.ImageUtil;
(ns MediaUtil (:require-macros [JR]))

(JR/register 'MediaUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (MediaUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (MediaUtil/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'MediaUtil)] (jinit_0 o) o))

    
(defn jm_saveImageFile_6 [this p_originalImageFile p_newImageFileName p_category p_mediaData p_newWidth p_newHeight]
  (let [ l_originalImageFile (volatile! p_originalImageFile) l_newImageFileName (volatile! p_newImageFileName) l_category (volatile! p_category) l_mediaData (volatile! p_mediaData) l_newWidth (volatile! p_newWidth) l_newHeight (volatile! p_newHeight) l_bufferedImage (volatile! nil) l_hashMap (volatile! nil) l_imageFile (volatile! nil) l_imageUtil (volatile! nil) l_newBufferedImage (volatile! nil) l_isWritten (volatile! nil) l_commonLabels (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (or (nil? @l_originalImageFile) (not (JR/invoke @l_originalImageFile :jm_isFile_0)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Original Image File Does Not Exist."))))
        (vreset! l_bufferedImage (JR/scall 'ImageIOUtil :jm_read_1 @l_originalImageFile))
        (if (nil? @l_bufferedImage)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to find ImageReader for this file."))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_hashMap (MediaUtil/jm_getImageBufferPropertyHashMap_1 @l_bufferedImage))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Image Properties: ") (JR/s (JR/to-string-of @l_hashMap))) this "saveImageFile()")))
        (vreset! l_imageFile (JR/scall 'AbFile :jm_createAbFile_1 (str (JR/s @l_category) (JR/s @l_newImageFileName))))
        (JR/invoke @l_imageFile :jm_createNewFile_0)
        (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
        (vreset! l_newBufferedImage (JR/invoke @l_imageUtil :jm_createBufferedImageForSave_3 @l_bufferedImage @l_newWidth @l_newHeight))
        (vreset! l_isWritten (JR/scall 'ImageIOUtil :jm_write_3 @l_newBufferedImage (JR/invoke @l_mediaData :jm_getName_0) @l_imageFile))
        (if (not @l_isWritten)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Unable to write."))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_commonLabels (JR/scall 'CommonLabels :jm_getInstance_0))
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Get Path: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_originalImageFile :jm_getPath_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nNewImageFileName: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_newImageFileName)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nCategory: ")
            (JR/invoke @l_stringBuffer :jm_append_1 @l_category)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nSave File Type: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_mediaData :jm_getName_0))
            (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 "\nNew") :jm_append_1 (JR/fget @l_commonLabels :WIDTH_LABEL))
            (JR/invoke @l_stringBuffer :jm_appendint_1 @l_newWidth)
            (JR/invoke (JR/invoke @l_stringBuffer :jm_append_1 "\nNew") :jm_append_1 (JR/fget @l_commonLabels :HEIGHT_LABEL))
            (JR/invoke @l_stringBuffer :jm_appendint_1 @l_newHeight)
            (JR/invoke @l_stringBuffer :jm_append_1 "\nFile Length: ")
            (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke @l_originalImageFile :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "\nNew File Length: ")
            (JR/invoke @l_stringBuffer :jm_appendlong_1 (JR/invoke @l_imageFile :jm_length_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "saveImageFile()")))))
(JR/signature 'MediaUtil :jm_saveImageFile_6 "Lorg/allbinary/logic/io/file/AbFile;Ljava/lang/String;Ljava/lang/String;Lorg/allbinary/logic/visual/media/MediaData;II" 'jm_saveImageFile_6)

    
(defn jm_getImageBufferPropertyHashMap_1 [p_bufferedImage]
  (let [this nil l_bufferedImage (volatile! p_bufferedImage) l_hashMap (volatile! nil) l_propertyStringArray (volatile! nil) l_propertyObject (volatile! nil) l_index (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_propertyStringArray (JR/invoke @l_bufferedImage :jm_getPropertyNames_0))
        (if (some? @l_propertyStringArray)
            (do
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/alen @l_propertyStringArray)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_propertyObject (JR/invoke @l_bufferedImage :jm_getProperty_1 (JR/aget* @l_propertyStringArray @l_index)))
                (JR/invoke @l_hashMap :jm_put_2 (JR/aget* @l_propertyStringArray @l_index) (JR/to-string-of @l_propertyObject))))))
        @l_hashMap))



